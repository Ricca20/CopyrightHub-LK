export enum ContributionType {
  COMPOSER = 'COMPOSER',
  LYRICIST = 'LYRICIST',
  PERFORMER = 'PERFORMER',
  PRODUCER = 'PRODUCER',
  OTHER = 'OTHER'
}

export interface Song {
  id: number;
  title: string;
  artistId: number;
  artistName: string;
  releaseYear?: number;
  isApproved: boolean;
  rights: SongRight[];
}

export interface SongRight {
  id: number;
  songId: number;
  contributorName: string;
  contributionType: ContributionType;
  percentage: number;
}

export interface SongRequest {
  title: string;
  artistId: number;
  releaseYear?: number;
}

export interface SongRightRequest {
  songId: number;
  contributorName: string;
  contributionType: ContributionType;
  percentage: number;
}
