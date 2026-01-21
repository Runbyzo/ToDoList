package ex

class NoteCollection{
    val notes = mutableMapOf<String, Note>()

    fun addNote(name: String, content: String?) {
        val newNote = Note(name, content)
        notes.put(name, newNote)
    }

    fun deleteNote(name: String) {
        notes.remove(name)
    }

    fun getNote(name: String): Note? {
        return notes[name]
    }

    fun changeNote(name: String, content: String?) {
        val newNote = Note(name, content)
        notes.put(name, newNote)
    }

    fun findNote(name: String): Map<String, Note> {
        val result = notes.filter { it.key == name }
        return result
    }
}