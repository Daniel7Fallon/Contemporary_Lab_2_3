package COMP47480.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import COMP47480.testing.PacketAnalyser.AnalysisResult;
import COMP47480.testing.PacketAnalyser.Status;

public class PacketAnalyserTest {
  
  private PacketAnalyser analyser;
  
  @BeforeEach
  public void setUp() {
    analyser = new PacketAnalyser();
  }
  
  // Example test - Valid packets with good quality
  @Test
  public void testGoodQuality() {
    AnalysisResult result = analyser.analysePackets(new int[]{200, 200, 200}, 250, false);
    assertEquals(Status.GOOD, result.getStatus());
  }
  
  // ----- CONDITION 1 -----
  // Basic Branch Testing: Test 1
  @Test
  public void test_NullPackets() {
	  AnalysisResult result = analyser.analysePackets(null, 100, true);
	  assertEquals(Status.INVALID, result.getStatus());
  }
  
  @Test
  public void test_NonPositiveMaxPacketSize() {
	  AnalysisResult result1 = analyser.analysePackets(new int[]{16}, 0, true);
	  assertEquals(Status.INVALID, result1.getStatus());
	  AnalysisResult result2 = analyser.analysePackets(new int[]{16}, -1, true);
	  assertEquals(Status.INVALID, result2.getStatus());
  }
  
  @Test
  public void test_EmptyPackets() {
	  AnalysisResult result = analyser.analysePackets(new int[]{}, 100, true);
	  assertEquals(Status.INVALID, result.getStatus());
  }
  
  // ----- ¬CONDITION 1 -----
  //Basic Branch Testing: Test 2
  @Test
  public void test_LargePacket() {
	  AnalysisResult result = analyser.analysePackets(new int[]{101}, 100, false);
	  assertEquals(Status.POOR, result.getStatus());
  }
  
  @Test
  public void test_LargePacketAndLargeTotalSize() {
	  AnalysisResult result = analyser.analysePackets(new int[]{101, 512}, 1024, false);
	  assertEquals(Status.GOOD, result.getStatus());
  }
  
  //Basic Branch Testing: Test 3
  @Test
  public void test_CheckSumFailure() {
	  AnalysisResult result = analyser.analysePackets(new int[]{9, 512}, 1024, true);
	  assertEquals(Status.GOOD, result.getStatus());
  }
  
  
  
  
}
