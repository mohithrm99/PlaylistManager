
public class PlaylistManagerTester {
  public static boolean testSongNodeConstructor() {
    boolean pass = false; // used to return true if all tests pass or false if they don't
    
    // reseting Song's id generator
    Song.resetIdGenerator();
    
    // Test single-argument constructor with valid song. Create a song and a
    // node, verify all fields are set correctly
    Song song = new Song("Fein", "Travis Scott", 191);
    SongNode node; // declaring outside try block to prevent scope issues
    try {
      node = new SongNode(song);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    if (!node.getSong().equals(song)) {
      System.out.println("Single argument test: node's song isn't Fein");
      return false;
    }
    if (node.getNext() != null) {
      System.out.println("Single argument test: node's next isn't null");
      return false;
    }
    if (node.getPrevious() != null) {
      System.out.println("Single argument test: node's previous isn't null");
      return false;
    }

    // Test three-argument constructor with valid inputs Create nodes with
    // previous/next references, verify all fields
    Song ransom = new Song("Ransom", "Lil Tecca", 160);
    SongNode nextNode = node;
    SongNode prevNode; // declaring outside try block to prevent scope issues
    try {
      prevNode = new SongNode(ransom);
      node = new SongNode(ransom, prevNode, nextNode);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    if (!node.getSong().equals(ransom)) {
      System.out.println("Multiple argument test: node's song isn't Ransom");
      return false;
    }
    if (node.getNext() != nextNode) {
      System.out.println("Multiple argument test: node's next isn't Fein");
      return false;
    }
    if (node.getPrevious() != prevNode) {
      System.out.println("Multiple argument test: node's previous isn't Ransom");
      return false;
    }

    // Test that null song throws IllegalArgumentException Try to create node
    // with null song, catch exception
    try {
      SongNode nullNode = new SongNode(null);
      return false;
    } catch (IllegalArgumentException e) {
      pass = true;
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    return pass;
  }

  public static boolean testSongNodeSetters() {
    // reseting Song's id generator
    Song.resetIdGenerator();

    // Create a SongNode
    Song fein = new Song("Fein", "Travis Scott", 191);
    SongNode node = new SongNode(fein);

    // Creating next and previous nodes
    Song ransom = new Song("Ransom", "Lil Tecca", 160);
    SongNode previousNode = new SongNode(ransom);
    Song despacito = new Song("Despacito", "Luis Fonsi ft. Daddy Yankee", 227);
    SongNode nextNode = new SongNode(despacito);

    // Test setNext() with valid node
    node.setNext(nextNode);
    if (node.getNext() != nextNode) {
      System.out.println("node's next song isn't Despacito");
      return false;
    }

    // Test setPrevious() with valid node
    node.setPrevious(previousNode);
    if (node.getPrevious() != previousNode) {
      System.out.println("node's previous song isn't Ransom");
      return false;
    }

    // Test setNext() with null
    node.setNext(null);
    if (node.getNext() != null) {
      System.out.println("node's next song isn't null");
      return false;
    }

    // Test setPrevious() with null
    node.setPrevious(null);
    if (node.getPrevious() != null) {
      System.out.println("node's previous song isn't null");
      return false;
    }

    // Verify getters return correct values after setting
    node.setPrevious(previousNode);
    node.setNext(nextNode);
    nextNode.setPrevious(node);
    previousNode.setNext(node);
    if (node.getPrevious() != previousNode) {
      System.out.println("get: node's previous song isn't Ransom");
      return false;
    }
    if (node.getNext() != nextNode) {
      System.out.println("get: node's next song isn't Despacito");
      return false;
    }
    if (nextNode.getPrevious() != node) {
      System.out.println("get: nextNodes's previous isn't set properly");
      return false;
    }
    if (previousNode.getNext() != node) {
      System.out.println("get: previousNodes's next isn't set properly");
      return false;
    }
    
    return true;
  }

  public static boolean testAddSong() {
    Song.resetIdGenerator(); // reseting Song's id generator
    PlaylistManager pm = new PlaylistManager(); // a new playlist manager for testing
    boolean pass = false; // used to return true if all tests pass or false if they don't
    // creating songs
    Song fein = new Song("Fein", "Travis Scott", 191);
    Song ransom = new Song("Ransom", "Lil Tecca", 160);
    Song despacito = new Song("Despacito", "Luis Fonsi ft. Daddy Yankee", 227);
    
    // Test adding to empty list
    try {
      pm.addSong(fein);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    if (!pm.getFirst().getSong().equals(fein) && !pm.getLast().getSong().equals(fein)) {
      System.out.println("adding to empty list failed");
      return false;
    }

    // Test adding multiple songs
    try {
      pm.addSong(ransom);
      pm.addSong(despacito);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    // Test that songs maintain order
    SongNode testNode = pm.getFirst();
    if (!testNode.getSong().equals(fein)) {
      System.out.println("first song isn't fein");
      return false;
    }
    testNode = testNode.getNext(); // traversing to next node
    if (!testNode.getSong().equals(ransom)) {
      System.out.println("second song isn't ransom");
      return false;
    }
    testNode = testNode.getNext(); // traversing to next node
    if (!testNode.getSong().equals(despacito)) {
      System.out.println("third song isn't despacito");
      return false;
    }
    // Test adding null song throws exception
    try {
      pm.addSong(null);
      return false;
    } catch (IllegalArgumentException e) {
      pass = true;
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    // Verify size updates correctly
    if (pm.size() != 3) {
      return false;
    }
    return pass;
  }

  public static boolean testAddSongAt() {
    Song.resetIdGenerator(); // reseting Song's id generator
    PlaylistManager pm = new PlaylistManager(); // a new playlist manager for testing
    boolean pass = false; // used to return true if all tests pass or false if they don't
    // creating songs
    Song fein = new Song("Fein", "Travis Scott", 191);
    Song ransom = new Song("Ransom", "Lil Tecca", 160);
    Song despacito = new Song("Despacito", "Luis Fonsi ft. Daddy Yankee", 227);
    pm.addSong(fein); // adding a song to make list non-empty
    
    // Test inserting at beginning (index 0)
    try {
      pm.addSongAt(0, ransom);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    if (!pm.getFirst().getSong().equals(ransom)) {
      System.out.println("inserting at beginning didn't work");
      return false;
    }

    // Test inserting at end (index == size)
    try {
      pm.addSongAt(pm.size(), despacito);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    if (!pm.getLast().getSong().equals(despacito)) {
      System.out.println("inserting at end didn't work");
      return false;
    }

    // Test inserting in middle
    try {
      pm.addSongAt(2, fein);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    if (!pm.getFirst().getNext().getNext().getSong().equals(fein)) {
      System.out.println("inserting in the middle didn't work");
      return false;
    }

    // Test invalid indices (negative, > size)
    try { // negative index
      pm.addSongAt(-2, fein);
      return false;
    } catch (IndexOutOfBoundsException e) {
      pass = true;
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    try { // > size index
      pm.addSongAt(10, fein);
      return false;
    } catch (IndexOutOfBoundsException e) {
      pass = true;
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    // Test null song throws exception
    try {
      pm.addSongAt(2, null);
      return false;
    } catch (IllegalArgumentException e) {
      pass = true;
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    return pass;
  }

  public static boolean testRemoveFromEmptyList() {
    // Create empty PlaylistManager
    PlaylistManager pm = new PlaylistManager();
    boolean pass = false; // used to return true if all tests pass or false if they don't

    // Try to remove at index 0 and verify IndexOutOfBoundsException is thrown
    try {
      pm.removeSong(0);
      return false;
    } catch (IndexOutOfBoundsException e) {
      pass = true;
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    return pass;
  }

  public static boolean testRemoveFromMultipleElementList() {
    // Create PlaylistManager with multiple songs
    Song.resetIdGenerator(); // reseting Song's id generator
    PlaylistManager pm = new PlaylistManager(); // a new playlist manager for testing
    boolean pass = false; // used to return true if all tests pass or false if they don't
    // creating songs
    Song fein = new Song("Fein", "Travis Scott", 191);
    Song ransom = new Song("Ransom", "Lil Tecca", 160);
    Song despacito = new Song("Despacito", "Luis Fonsi ft. Daddy Yankee", 227);
    Song removedSong; // this will hold the song that was removed
    pm.addSong(fein); // adding songs to make list non-empty
    pm.addSong(ransom);
    pm.addSong(despacito);
    pm.addSong(fein);
    pm.addSong(ransom);
    pm.addSong(despacito);

    // Test removing from beginning
    try {
      removedSong = pm.removeSong(0);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    if (!pm.getFirst().getSong().equals(ransom) || !removedSong.equals(fein)) {
      System.out.println("removing from beginning didn't work");
      return false;
    }

    // Test removing from end
    try {
      removedSong = pm.removeSong(pm.size() - 1);
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    if (!pm.getLast().getSong().equals(ransom) || !removedSong.equals(despacito)) {
      System.out.println("removing from end didn't work");
      return false;
    }

    // Test removing from middle
    try {
      removedSong = pm.removeSong(2);
    } catch (Exception e) {
      System.out.println("middle: " + e.getMessage());
      return false;
    }
    if (!pm.getFirst().getNext().getNext().getSong().equals(ransom) || !removedSong.equals(fein)) {
      System.out.println("removing from middle didn't work");
      System.out.println(pm.getFirst().getNext().getNext().getSong());
      System.out.println(removedSong);
      return false;
    }

    // Verify proper relinking of nodes
    if (!pm.getFirst().getSong().equals(ransom)) {
      System.out.println("1st node is not ransom");
      return false;
    }
    if (!pm.getFirst().getNext().getSong().equals(despacito)) {
      System.out.println("2nd node is not despacito");
      return false;
    }
    if (!pm.getFirst().getNext().getNext().getSong().equals(ransom)) {
      System.out.println("3rd node is not ransom");
      return false;
    }

    if (!pm.getLast().getSong().equals(ransom)) {
      System.out.println("3rd node is not ransom");
      return false;
    }
    if (!pm.getLast().getPrevious().getSong().equals(despacito)) {
      System.out.println("2nd node is not despacito");
      return false;
    }
    if (!pm.getLast().getPrevious().getPrevious().getSong().equals(ransom)) {
      System.out.println("1st node is not ransom");
      return false;
    }

    // Test invalid index handling
    try { // removing at negative index
      pm.removeSong(-2);
      return false;
    } catch (IndexOutOfBoundsException e) {
      pass = true;
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    try { // at size index
      pm.removeSong(pm.size());
      return false;
    } catch (IndexOutOfBoundsException e) {
      pass = true;
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    return pass;
  }

  public static boolean testPlay() {
    Song.resetIdGenerator(); // reseting Song's id generator
    PlaylistManager pm = new PlaylistManager(); // a new playlist manager for testing
    Song playingSong; // holds the song returned by play
    // creating songs
    Song fein = new Song("Fein", "Travis Scott", 191);
    Song ransom = new Song("Ransom", "Lil Tecca", 160);
    Song despacito = new Song("Despacito", "Luis Fonsi ft. Daddy Yankee", 227);
    // Test play() on empty playlist (should return null)
    playingSong = pm.play();
    if (playingSong != null) {
      return false;
    }

    // Test play() on non-empty playlist
    pm.addSong(fein); // adding songs to make list non-empty
    pm.addSong(ransom);
    pm.addSong(despacito);

    playingSong = pm.play();

    // Verify nowPlaying is set correctly
    if (!pm.getNowPlaying().equals(fein)) {
      return false;
    }

    // Verify correct song is returned
    if (!playingSong.equals(fein)) {
      return false;
    }

    return true;
  }

  public static void main(String[] args) {
    System.out.println("Running PlaylistManager Tests...\n");

    int passed = 0;
    int failed = 0;

    // Run all test methods
    System.out.println(
        "testSongNodeConstructor: " + (testSongNodeConstructor() ? "PASSED" : "FAILED"));
    if (testSongNodeConstructor()) {
      passed++;
    } else {
      failed++;
    }

    System.out.println("testSongNodeSetters: " + (testSongNodeSetters() ? "PASSED" : "FAILED"));
    if (testSongNodeSetters()) {
      passed++;
    } else {
      failed++;
    }

    System.out.println("testAddSong: " + (testAddSong() ? "PASSED" : "FAILED"));
    if (testAddSong()) {
      passed++;
    } else {
      failed++;
    }

    System.out.println("testAddSongAt: " + (testAddSongAt() ? "PASSED" : "FAILED"));
    if (testAddSongAt()) {
      passed++;
    } else {
      failed++;
    }

    System.out.println(
        "testRemoveFromEmptyList: " + (testRemoveFromEmptyList() ? "PASSED" : "FAILED"));
    if (testRemoveFromEmptyList()) {
      passed++;
    } else {
      failed++;
    }

    System.out.println("testRemoveFromMultipleElementList: "
        + (testRemoveFromMultipleElementList() ? "PASSED" : "FAILED"));
    if (testRemoveFromMultipleElementList()) {
      passed++;
    } else {
      failed++;
    }

    System.out.println("testPlay: " + (testPlay() ? "PASSED" : "FAILED"));
    if (testPlay()) {
      passed++;
    } else {
      failed++;
    }

    // Print summary
    System.out.println("\n========================================");
    System.out.println("TESTING COMPLETE");
    System.out.println("Passed: " + passed + "/" + (passed + failed));
    System.out.println("Failed: " + failed + "/" + (passed + failed));
    System.out.println("========================================");
  }
}