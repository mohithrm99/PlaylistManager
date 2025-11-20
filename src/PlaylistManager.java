
public class PlaylistManager {
  // data fields
  private SongNode head; // First song in playlist
  private SongNode tail; // Last song in playlist
  private SongNode nowPlaying; // Currently playing song
  private int size; // Number of songs
  private boolean repeatMode; // If true, playlist loops

  public PlaylistManager() {
    head = null;
    tail = null;
    nowPlaying = null;
    size = 0;
    repeatMode = false;
  }

  public void addSong(Song song) {
    if (song == null) {
      throw new IllegalArgumentException("song is null");
    }
    SongNode addNode = new SongNode(song); // initializes a new node

    if (tail == null) { // if the list is empty, make head also this addNode
      head = addNode;
      tail = addNode;
    } else {
      addNode.setPrevious(tail);
      tail.setNext(addNode);
      tail = addNode;
    }
    size++; // incrementing size
  }

  //Adds a song to the specified index.
  public void addSongAt(int index, Song song) {
    if (song == null) {
      throw new IllegalArgumentException("song is null");
    }
    if (index > size || index < 0) {
      throw new IndexOutOfBoundsException("index out of bounds: " + index);
    }
    SongNode addNode = new SongNode(song); // initializes a new node
    int counter = -1; // holds the index of the current node;
    SongNode currNode = head; // holds the current node;

    if (index == 0) { // adding at head
      addNode.setNext(head);
      head.setPrevious(addNode);
      head = addNode;
      size++; // incrementing size
    } else if (index == size) { // adding at tail (preventing 0(n) time)
      addSong(song);
    } else {
      while (counter < index - 2 && currNode != null) {
        currNode = currNode.getNext();
        counter++;
      }
      addNode.setNext(currNode.getNext());
      currNode.getNext().setPrevious(addNode);
      currNode.setNext(addNode);
      addNode.setPrevious(currNode);
      size++; // incrementing size
    }
  }

  public Song removeSong(int index) {
    if (index >= size || index < 0) {
      throw new IndexOutOfBoundsException("index out of bounds: " + index);
    }
    int counter = -1; // holds the index of the current node;
    SongNode currNode = head; // holds the current node;
    SongNode returnNode; // holds the node of the song we will return

    if (index == 0) {
      returnNode = head;
      if (returnNode == nowPlaying) {
        nowPlaying = null;
      }
      head.getNext().setPrevious(null);
      head = head.getNext();
    } else if (index == size - 1) {
      returnNode = tail;
      if (returnNode == nowPlaying) {
        nowPlaying = null;
      }
      tail.getPrevious().setNext(null);
      tail = tail.getPrevious();
    } else {
      while (counter < index - 2 && currNode != null) {
        currNode = currNode.getNext();
        counter++;
      }

      returnNode = currNode.getNext();
      if (returnNode == nowPlaying) {
        nowPlaying = null;
      }
      if (currNode.getNext().getNext() != null) {
        currNode.getNext().getNext().setPrevious(currNode);
      }
      currNode.setNext(currNode.getNext().getNext());
    }
    size--;
    return returnNode.getSong();
  }

  public Song play() {
    nowPlaying = head;
    if (nowPlaying == null) { // avoiding NPE
      return null;
    }
    return nowPlaying.getSong();
  }

  public Song playNext() {
    if (nowPlaying == null) { // returning null if nowPlaying is null
      return null;
    }

    if (nowPlaying == tail) { // checking if we are at the end of the playlist
      if (repeatMode) { // if repeat mode is on, go to beginning
        nowPlaying = head;
      } else { // if repeat mode is off, return null
        return null;
      }
    } else {
      nowPlaying = nowPlaying.getNext();
    }

    return nowPlaying.getSong();
  }

  public Song playPrevious() {
    if (nowPlaying == null) { // returning null if nowPlaying is null
      return null;
    }

    if (nowPlaying == head) {
      if (repeatMode) { // if repeat mode is on, go to end
        nowPlaying = tail;
      } else { // if repeat mode is off, return null
        return null;
      }
    } else {
      nowPlaying = nowPlaying.getPrevious();
    }

    return nowPlaying.getSong();
  }

  public Song getNowPlaying() {
    if (nowPlaying == null) {
      return null;
    }
    return nowPlaying.getSong();
  }

  protected SongNode getFirst() {
    return this.head;
  }

  protected SongNode getLast() {
    return this.tail;
  }

  public void clear() {
    head = null;
    tail = null;
    nowPlaying = null;
    size = 0;
    repeatMode = false;
  }

  @Override
  public String toString() {
    String contents = "Playlist (" + size + " songs):\n";
    SongNode currNode = head; // this node will be used to traverse the list

    for (int i = 0; i < size; i++) {
      contents += (i + 1) + ". " + currNode.getSong();
      if (currNode == nowPlaying) {
        contents += " <-- NOW PLAYING";
      }
      contents += "\n";
      currNode = currNode.getNext();
    }

    return contents;
  }

  // Getters and setters
  public int size() {
    return size;
  }

  public boolean isEmpty() {
    return size == 0;
  }

  public void setRepeatMode(boolean mode) {
    repeatMode = mode;
  }

  public boolean getRepeatMode() {
    return repeatMode;
  }
}
