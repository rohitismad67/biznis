const { Client, LocalAuth } = require('whatsapp-web.js');
const qrcode = require('qrcode-terminal');
const express = require('express');

const app = express();
app.use(express.json());

const client = new Client({
    authStrategy: new LocalAuth(),
    puppeteer: { 
        args: ['--no-sandbox', '--disable-setuid-sandbox'] 
    }
});

client.on('qr', (qr) => {
    qrcode.generate(qr, { small: true });
    console.log('SCAN THIS QR CODE WITH WHATSAPP');
});

client.on('ready', () => {
    console.log('WhatsApp Service is Ready!');
});

client.on('auth_failure', (msg) => {
    console.error('AUTHENTICATION FAILURE:', msg);
});

client.on('disconnected', (reason) => {
    console.log('CLIENT DISCONNECTED:', reason);
    // Optional: client.initialize();
});

app.post('/send-otp', async (req, res) => {
    const { phoneNumber, message } = req.body;
    
    if (!phoneNumber || !message) {
        return res.status(400).send({ status: 'Failed', error: 'Missing phoneNumber or message' });
    }

    try {
        const chatId = phoneNumber.includes('@c.us') ? phoneNumber : `${phoneNumber.replace('+', '')}@c.us`;
        await client.sendMessage(chatId, message);
        res.status(200).send({ status: 'Success' });
    } catch (err) {
        console.error('SEND MESSAGE ERROR:', err);
        res.status(500).send({ status: 'Failed', error: err.message });
    }
});

client.initialize();
app.listen(3001, () => console.log('Sidecar running on port 3001'));
