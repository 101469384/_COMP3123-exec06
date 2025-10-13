const mongoose = require('mongoose');

const NoteSchema = new mongoose.Schema({
    noteTitle:       { type: String, required: true, trim: true },
    noteDescription: { type: String, required: true, trim: true },
    priority:        { type: String, enum: ['HIGH', 'MEDIUM', 'LOW'], default: 'LOW' },
    dateAdded:       { type: Date, default: Date.now },
    dateUpdated:     { type: Date, default: Date.now }
});

// auto update dateUpdated on updates
NoteSchema.pre('findOneAndUpdate', function (next) {
    this.set({ dateUpdated: new Date() });
    next();
});

module.exports = mongoose.model('Note', NoteSchema);


//TODO - Create Note Schema here having fields
//      - noteTitle
//      - noteDescription
//      - priority (Value can be HIGH, LOW or MEDUIM)
//      - dateAdded
//      - dateUpdated
