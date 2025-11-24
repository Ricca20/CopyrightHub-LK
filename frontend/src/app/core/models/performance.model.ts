export interface PerformanceReport {
  id: number;
  eventId: number;
  eventName: string;
  verifiedByAdmin: boolean;
  violations: string;
  hasViolations: boolean;
}

export interface PerformanceReportRequest {
  eventId: number;
  performedSongIds: number[];
  notes?: string;
}
