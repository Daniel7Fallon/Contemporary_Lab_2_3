package COMP47480.testing;

/**
 * A utility class for validating and analyzing sequences of data packets.
 */

public class PacketAnalyser {  
  /**
   * Analyses a sequence of data packets and determines their validity and quality.
   * 
   * This method is the focus of the testing exercise.
   * 
   * @param packets: Array of packet sizes in bytes
   * @param maxPacketSize: Maximum allowed packet size in bytes
   * @param requireChecksum: Whether packets must have checksum validation
   * @return An AnalysisResult object indicating the status and quality metrics
   */
  public AnalysisResult analysePackets(int[] packets, int maxPacketSize, boolean requireChecksum) {
    // Decision 1: Input validation
    if (packets == null || packets.length == 0 || maxPacketSize <= 0)
      return new AnalysisResult(Status.INVALID, 0, 0, "Invalid input parameters");
  
    int totalSize = 0;
    int errorCount = 0;
  
    // Loop 1: Calculate total size and count errors
    for (int i = 0; i < packets.length; i++)
      if (packets[i] > 0 && packets[i] <= maxPacketSize) // Decision 2
        totalSize += packets[i];
      else 
        errorCount++;
  
    int checksumFailures = 0;
  
    // Loop 2: Validate checksums if required
    for (int i = 0; i < packets.length; i++)
      if (requireChecksum && packets[i] % 8 != 0)  // Decision 3
        checksumFailures++;
  
    // Determine quality (MC/DC TARGET)
    if (totalSize >= 512 || (errorCount == 0 && !requireChecksum))  // Decision 4
      return new AnalysisResult(Status.GOOD, packets.length - errorCount, totalSize,
        "Packet sequence quality is good");
  
    return new AnalysisResult(Status.POOR, packets.length - errorCount, totalSize,
      "Packet sequence quality is poor");
  }
  
  /****** Code below can be largely ignored for this exercise ******/
  
  /**
   * Represents the result of packet analysis
   */
  public static class AnalysisResult {
    private final Status status;
    private final int validPacketCount;
    private final int totalSize;
    private final String message;
    
    public AnalysisResult(Status status, int validPacketCount, int totalSize, String message) {
      this.status = status;
      this.validPacketCount = validPacketCount;
      this.totalSize = totalSize;
      this.message = message;
    }
    
    public Status getStatus() {
      return status;
    }
    
    public int getValidPacketCount() {
      return validPacketCount;
    }
    
    public int getTotalSize() {
      return totalSize;
    }
    
    public String getMessage() {
      return message;
    }
    
    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      AnalysisResult that = (AnalysisResult) o;
      return status == that.status && 
        validPacketCount == that.validPacketCount && 
        totalSize == that.totalSize;
    }
    
    @Override
    public int hashCode() {
      int result = status.hashCode();
      result = 31 * result + validPacketCount;
      result = 31 * result + totalSize;
      return result;
    }
  }
  
  /**
   * Enumeration of possible analysis statuses
   */
  public enum Status {
    INVALID,
    GOOD,
    POOR
  }
}
