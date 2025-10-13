const express = require('express');
const mongoose = require('mongoose');

const DB_URL = "mongodb://lab:lab@127.0.0.1:27017/notesdb?authSource=admin";
const PORT = process.env.PORT || 8081;

const app = express();
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

app.get('/', (_req, res) => res.send('<h1>Welcome to Note taking application - Week06 Exercise</h1>'));

// ✅ mount the routes under /api
const noteRoutes = require('./routes/NoteRoutes');
app.use('/api', noteRoutes);

mongoose.connect(DB_URL, { useNewUrlParser: true, useUnifiedTopology: true })
    .then(() => {
        console.log('Connected to MongoDB successfully!');
        app.listen(PORT, () => console.log(`Server is running on port ${PORT}`));
    })
    .catch(err => {
        console.error('DB connect error:', err);
        process.exit(1);
    });



