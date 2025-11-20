
public class SongNode {
  private Song song; // The song data
  private SongNode next; // Reference to next node
  private SongNode previous; // Reference to previous node

  public SongNode(Song song) {
    if (song == null) {
      throw new IllegalArgumentException();
    }

    this.song = song;
    this.next = null;
    this.previous = null;
  }

  public SongNode(Song song, SongNode previous, SongNode next) {
    if (song == null) {
      throw new IllegalArgumentException();
    }

    this.song = song;
    this.previous = previous;
    this.next = next;
  }

  public Song getSong() {
    return this.song;
  }

  public SongNode getNext() {
    return this.next;
  }

  public SongNode getPrevious() {
    return this.previous;
  }

  public void setNext(SongNode next) {
    this.next = next;
  }

  public void setPrevious(SongNode previous) {
    this.previous = previous;
  }
}
