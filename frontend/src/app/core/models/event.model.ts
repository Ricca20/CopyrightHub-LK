export interface Event {
  id: number;
  organizerId: number;
  organizerName: string;
  name: string;
  location: string;
  date: string;
  isApproved: boolean;
  songTitles: string[];
}

export interface EventRequest {
  organizerId: number;
  name: string;
  location: string;
  date: string;
  songIds: number[];
}
