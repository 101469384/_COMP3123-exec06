const Note = require('../models/NotesModel');
const express = require('express');
const noteRoutes = express.Router();

const badReq = (res, msg) => res.status(400).send({ message: msg });

// CREATE
noteRoutes.post('/notes', async (req, res) => {
    const { noteTitle, noteDescription, priority } = req.body;
    if (!noteTitle || !noteDescription) return badReq(res, 'Title and description are required');
    try {
        const note = await Note.create({ noteTitle, noteDescription, priority });
        res.status(201).json(note);
    } catch (e) {
        res.status(500).send({ message: e.message });
    }
});

// ✅ READ ALL
noteRoutes.get('/notes', async (_req, res) => {
    try {
        const notes = await Note.find().sort({ dateAdded: -1 });
        res.json(notes);
    } catch (e) {
        res.status(500).send({ message: e.message });
    }
});

// READ ONE
noteRoutes.get('/notes/:noteId', async (req, res) => {
    try {
        const note = await Note.findById(req.params.noteId);
        if (!note) return res.status(404).send({ message: 'Note not found' });
        res.json(note);
    } catch {
        res.status(400).send({ message: 'Invalid noteId' });
    }
});

// UPDATE
noteRoutes.put('/notes/:noteId', async (req, res) => {
    const { noteTitle, noteDescription, priority } = req.body;
    if (!noteTitle || !noteDescription) return badReq(res, 'Title and description are required');
    try {
        const note = await Note.findOneAndUpdate(
            { _id: req.params.noteId },
            { noteTitle, noteDescription, priority, dateUpdated: new Date() },
            { new: true, runValidators: true }
        );
        if (!note) return res.status(404).send({ message: 'Note not found' });
        res.json(note);
    } catch {
        res.status(400).send({ message: 'Invalid data or noteId' });
    }
});

// DELETE
noteRoutes.delete('/notes/:noteId', async (req, res) => {
    try {
        const deleted = await Note.findByIdAndRemove(req.params.noteId);
        if (!deleted) return res.status(404).send({ message: 'Note not found' });
        res.json({ message: 'Note deleted', id: deleted._id });
    } catch {
        res.status(400).send({ message: 'Invalid noteId' });
    }
});

module.exports = noteRoutes;

