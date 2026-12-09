package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dm9 extends am9 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm9(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // defpackage.am9
    public final void a(bjd bjdVar) {
        switch (this.c) {
            case 0:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS collected_items (\n    trakt_id INTEGER NOT NULL,\n    item_media_type TEXT NOT NULL,\n    collected_at TEXT NOT NULL,\n    updated_at TEXT,\n    collected_episode_count INTEGER,\n    collected_season_count INTEGER,\n    PRIMARY KEY(trakt_id, item_media_type)\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_collected_items_collected_at ON collected_items (collected_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_collected_items_item_media_type ON collected_items (item_media_type)");
                qt.u(bjdVar, "UPDATE sync_metadata\nSET last_pulled_remote_activity_at = NULL\nWHERE category IN ('MOVIES_COLLECTED', 'EPISODES_COLLECTED')");
                break;
            case 1:
                qt.u(bjdVar, "UPDATE shows SET trakt_last_updated_at = NULL\nWHERE (completed_episodes > 0 OR last_watched_at IS NOT NULL)\nAND trakt_id NOT IN (SELECT DISTINCT show_trakt_id FROM seasons)");
                qt.u(bjdVar, "UPDATE shows SET metadata_refreshed_at = NULL\nWHERE is_in_watchlist = 1\nAND metadata_refreshed_at IS NOT NULL\nAND trakt_id NOT IN (SELECT DISTINCT show_trakt_id FROM seasons)");
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL\nWHERE category = 'EPISODES_WATCHED'");
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL\nWHERE category = 'EPISODES_COLLECTED'");
                break;
            case 2:
                qt.u(bjdVar, "UPDATE shows SET\n    trakt_last_updated_at = NULL,\n    metadata_refreshed_at = NULL\nWHERE trakt_id NOT IN (SELECT DISTINCT show_trakt_id FROM seasons)\nAND (\n    is_in_watchlist = 1\n    OR completed_episodes > 0\n    OR last_watched_at IS NOT NULL\n    OR user_rating IS NOT NULL\n    OR trakt_id IN (\n        SELECT c.trakt_id\n        FROM collected_items c\n        WHERE c.item_media_type = 'SHOW'\n    )\n)");
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL\nWHERE category IN ('EPISODES_WATCHED', 'EPISODES_COLLECTED')");
                break;
            case 3:
                qt.u(bjdVar, "UPDATE shows SET\n    trakt_last_updated_at = NULL,\n    metadata_refreshed_at = NULL\nWHERE trakt_last_updated_at IS NOT NULL\nAND completed_episodes > 0\nAND trakt_id NOT IN (\n    SELECT DISTINCT show_trakt_id FROM episodes WHERE is_watched = 1\n)");
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL\nWHERE category IN ('EPISODES_WATCHED', 'EPISODES_COLLECTED')");
                break;
            case 4:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS watch_providers (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    tmdb_id INTEGER NOT NULL,\n    media_type TEXT NOT NULL,\n    provider_id INTEGER NOT NULL,\n    provider_name TEXT NOT NULL,\n    logo_path TEXT,\n    provider_type TEXT NOT NULL,\n    display_priority INTEGER NOT NULL DEFAULT 0,\n    country_code TEXT NOT NULL,\n    updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_providers_tmdb_id_media_type ON watch_providers(tmdb_id, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_providers_provider_id_country_code ON watch_providers(provider_id, country_code)");
                break;
            case 5:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS favourite_items (\n    trakt_id INTEGER NOT NULL,\n    item_media_type TEXT NOT NULL,\n    listed_at TEXT NOT NULL,\n    notes TEXT DEFAULT NULL,\n    rank INTEGER NOT NULL DEFAULT 0,\n    list_item_id INTEGER DEFAULT NULL,\n    PRIMARY KEY(trakt_id, item_media_type)\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_favourite_items_listed_at ON favourite_items(listed_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_favourite_items_item_media_type ON favourite_items(item_media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_favourite_items_rank ON favourite_items(rank)");
                break;
            case 6:
                qt.u(bjdVar, "ALTER TABLE `shows` ADD COLUMN `seasons_refreshed_at` INTEGER");
                qt.u(bjdVar, "DELETE FROM notes WHERE id NOT IN (\n    SELECT MIN(id) FROM notes\n    GROUP BY media_type, trakt_id,\n             COALESCE(season_number, -1),\n             COALESCE(episode_number, -1)\n)");
                qt.u(bjdVar, "ALTER TABLE notes RENAME TO notes_old");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS notes (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    trakt_note_id INTEGER,\n    media_type TEXT NOT NULL,\n    trakt_id INTEGER NOT NULL,\n    season_number INTEGER NOT NULL,\n    episode_number INTEGER NOT NULL,\n    note_text TEXT NOT NULL,\n    created_at TEXT,\n    updated_at TEXT,\n    local_updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "INSERT INTO notes (id, trakt_note_id, media_type, trakt_id,\n    season_number, episode_number, note_text, created_at, updated_at, local_updated_at)\nSELECT id, trakt_note_id, media_type, trakt_id,\n    COALESCE(season_number, -1),\n    COALESCE(episode_number, -1),\n    note_text, created_at, updated_at, local_updated_at\nFROM notes_old");
                qt.u(bjdVar, "DROP TABLE notes_old");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_notes_media_type_trakt_id_season_number_episode_number ON notes (media_type, trakt_id, season_number, episode_number)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_notes_trakt_note_id ON notes (trakt_note_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS credits (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    tmdb_id INTEGER NOT NULL,\n    media_type TEXT NOT NULL,\n    person_id INTEGER NOT NULL,\n    person_name TEXT NOT NULL,\n    credit_type TEXT NOT NULL,\n    character TEXT,\n    job TEXT,\n    department TEXT,\n    profile_path TEXT,\n    display_order INTEGER NOT NULL DEFAULT 0,\n    popularity REAL,\n    updated_at INTEGER NOT NULL,\n    gender INTEGER NOT NULL DEFAULT 0\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_credits_tmdb_id_media_type ON credits(tmdb_id, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_credits_person_id ON credits(person_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_credits_credit_type_tmdb_id_media_type ON credits(credit_type, tmdb_id, media_type)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS production_companies (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    tmdb_id INTEGER NOT NULL,\n    media_type TEXT NOT NULL,\n    company_id INTEGER NOT NULL,\n    company_name TEXT NOT NULL,\n    logo_path TEXT,\n    origin_country TEXT,\n    updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_production_companies_tmdb_id_media_type ON production_companies(tmdb_id, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_production_companies_company_id ON production_companies(company_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS genres (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    tmdb_id INTEGER NOT NULL,\n    media_type TEXT NOT NULL,\n    genre_id INTEGER NOT NULL,\n    genre_name TEXT NOT NULL,\n    updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_genres_tmdb_id_media_type ON genres(tmdb_id, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_genres_genre_id ON genres(genre_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS watch_history (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    trakt_history_id INTEGER NOT NULL,\n    watched_at TEXT NOT NULL,\n    media_action TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    media_trakt_id INTEGER NOT NULL,\n    media_tmdb_id INTEGER,\n    media_title TEXT,\n    media_year INTEGER,\n    show_trakt_id INTEGER,\n    show_tmdb_id INTEGER,\n    show_title TEXT,\n    season_number INTEGER,\n    episode_number INTEGER,\n    runtime INTEGER,\n    still_url TEXT,\n    watched_hour INTEGER DEFAULT NULL,\n    watched_day_of_week INTEGER DEFAULT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_watch_history_trakt_history_id ON watch_history(trakt_history_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_watched_at ON watch_history(watched_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_media_type_watched_at ON watch_history(media_type, watched_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_media_trakt_id_media_type ON watch_history(media_trakt_id, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_show_trakt_id ON watch_history(show_trakt_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_watched_hour ON watch_history(watched_hour)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_watched_day_of_week ON watch_history(watched_day_of_week)");
                break;
            case 7:
                qt.u(bjdVar, "UPDATE shows SET metadata_refreshed_at = NULL, seasons_refreshed_at = NULL");
                qt.u(bjdVar, "UPDATE movies SET metadata_refreshed_at = NULL");
                break;
            case 8:
                qt.u(bjdVar, "ALTER TABLE local_list_items ADD COLUMN imdb_id TEXT DEFAULT NULL");
                qt.u(bjdVar, "ALTER TABLE local_list_items ADD COLUMN tmdb_id INTEGER DEFAULT NULL");
                qt.u(bjdVar, "ALTER TABLE local_list_items ADD COLUMN slug TEXT DEFAULT NULL");
                qt.u(bjdVar, "ALTER TABLE local_list_items ADD COLUMN tvdb_id INTEGER DEFAULT NULL");
                qt.u(bjdVar, "UPDATE local_list_items SET imdb_id = (\n    SELECT m.imdb_id FROM movies m\n    WHERE m.trakt_id = local_list_items.trakt_id\n), tmdb_id = (\n    SELECT m.tmdb_id FROM movies m\n    WHERE m.trakt_id = local_list_items.trakt_id\n), slug = (\n    SELECT m.slug FROM movies m\n    WHERE m.trakt_id = local_list_items.trakt_id\n) WHERE media_type = 'MOVIE'");
                qt.u(bjdVar, "UPDATE local_list_items SET imdb_id = (\n    SELECT s.imdb_id FROM shows s\n    WHERE s.trakt_id = local_list_items.trakt_id\n), tmdb_id = (\n    SELECT s.tmdb_id FROM shows s\n    WHERE s.trakt_id = local_list_items.trakt_id\n), slug = (\n    SELECT s.slug FROM shows s\n    WHERE s.trakt_id = local_list_items.trakt_id\n), tvdb_id = (\n    SELECT s.tvdb_id FROM shows s\n    WHERE s.trakt_id = local_list_items.trakt_id\n) WHERE media_type = 'SHOW'");
                break;
            case 9:
                qt.u(bjdVar, "ALTER TABLE episodes RENAME TO episodes_old");
                qt.u(bjdVar, "ALTER TABLE seasons RENAME TO seasons_old");
                qt.u(bjdVar, "ALTER TABLE shows RENAME TO shows_old");
                qt.u(bjdVar, "ALTER TABLE movies RENAME TO movies_old");
                qt.u(bjdVar, "ALTER TABLE collected_items RENAME TO collected_items_old");
                qt.u(bjdVar, "ALTER TABLE favourite_items RENAME TO favourite_items_old");
                qt.u(bjdVar, "ALTER TABLE hidden_items RENAME TO hidden_items_old");
                qt.u(bjdVar, "ALTER TABLE notes RENAME TO notes_old");
                qt.u(bjdVar, "ALTER TABLE shown_notifications RENAME TO shown_notifications_old");
                qt.u(bjdVar, "ALTER TABLE sync_queue RENAME TO sync_queue_old");
                qt.u(bjdVar, "ALTER TABLE watch_history RENAME TO watch_history_old");
                qt.u(bjdVar, "ALTER TABLE media_cache RENAME TO media_cache_old");
                qt.u(bjdVar, "ALTER TABLE local_list_items RENAME TO local_list_items_old");
                qt.u(bjdVar, "ALTER TABLE local_lists RENAME TO local_lists_old");
                qt.u(bjdVar, "ALTER TABLE liked_lists RENAME TO liked_lists_old");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS movies (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    backend_id TEXT NOT NULL,\n    tmdb_id INTEGER,\n    imdb_id TEXT,\n    slug TEXT,\n    title TEXT NOT NULL,\n    year INTEGER,\n    watch_state TEXT NOT NULL DEFAULT 'DEFAULT',\n    user_rating INTEGER,\n    watched_at TEXT,\n    watchlisted_at TEXT,\n    rated_at TEXT,\n    updated_at INTEGER NOT NULL,\n    runtime INTEGER,\n    rating REAL,\n    release_date TEXT,\n    metadata_refreshed_at INTEGER,\n    plays INTEGER NOT NULL DEFAULT 0\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_movies_backend_id ON movies (backend_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_movies_tmdb_id");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_movies_tmdb_id ON movies (tmdb_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_movies_imdb_id");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_movies_imdb_id ON movies (imdb_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_movies_watch_state");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_movies_watch_state ON movies (watch_state)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS shows (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    backend_id TEXT NOT NULL,\n    tmdb_id INTEGER,\n    imdb_id TEXT,\n    tvdb_id INTEGER,\n    slug TEXT,\n    title TEXT NOT NULL,\n    year INTEGER,\n    first_aired TEXT,\n    is_in_watchlist INTEGER NOT NULL DEFAULT 0,\n    user_rating INTEGER,\n    aired_episodes INTEGER,\n    completed_episodes INTEGER,\n    specials_completed INTEGER NOT NULL DEFAULT 0,\n    last_watched_at TEXT,\n    watchlisted_at TEXT,\n    rated_at TEXT,\n    backend_last_updated_at TEXT,\n    updated_at INTEGER NOT NULL,\n    metadata_refreshed_at INTEGER,\n    seasons_refreshed_at INTEGER,\n    runtime INTEGER,\n    rating REAL,\n    plays INTEGER NOT NULL DEFAULT 0\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_shows_backend_id ON shows (backend_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_shows_tmdb_id");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_tmdb_id ON shows (tmdb_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_shows_imdb_id");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_imdb_id ON shows (imdb_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_shows_is_in_watchlist");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_is_in_watchlist ON shows (is_in_watchlist)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS seasons (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    show_backend_id TEXT NOT NULL,\n    season_number INTEGER NOT NULL,\n    backend_id TEXT,\n    tmdb_id INTEGER,\n    aired_episodes INTEGER,\n    completed_episodes INTEGER,\n    is_in_watchlist INTEGER NOT NULL DEFAULT 0,\n    watchlisted_at TEXT,\n    last_watched_at TEXT,\n    user_rating INTEGER,\n    rated_at TEXT,\n    FOREIGN KEY(show_backend_id) REFERENCES shows(backend_id) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_seasons_show_backend_id_season_number ON seasons (show_backend_id, season_number)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_seasons_backend_id ON seasons (backend_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS episodes (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    show_backend_id TEXT NOT NULL,\n    season_number INTEGER NOT NULL,\n    episode_number INTEGER NOT NULL,\n    backend_id TEXT,\n    tmdb_id INTEGER,\n    imdb_id TEXT,\n    first_aired TEXT,\n    title TEXT,\n    is_watched INTEGER NOT NULL DEFAULT 0,\n    watched_at TEXT,\n    user_rating INTEGER,\n    rated_at TEXT,\n    runtime INTEGER,\n    rating REAL,\n    plays INTEGER NOT NULL DEFAULT 0,\n    FOREIGN KEY(show_backend_id, season_number) REFERENCES seasons(show_backend_id, season_number) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_episodes_show_backend_id_season_number_episode_number ON episodes (show_backend_id, season_number, episode_number)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_episodes_show_backend_id_season_number ON episodes (show_backend_id, season_number)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_episodes_backend_id ON episodes (backend_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_episodes_show_backend_id_is_watched ON episodes (show_backend_id, is_watched)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS collected_items (\n    backend_id TEXT NOT NULL,\n    item_media_type TEXT NOT NULL,\n    collected_at TEXT NOT NULL,\n    updated_at TEXT,\n    collected_episode_count INTEGER,\n    collected_season_count INTEGER,\n    PRIMARY KEY(backend_id, item_media_type)\n)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_collected_items_collected_at");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_collected_items_collected_at ON collected_items (collected_at)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_collected_items_item_media_type");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_collected_items_item_media_type ON collected_items (item_media_type)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS favourite_items (\n    backend_id TEXT NOT NULL,\n    item_media_type TEXT NOT NULL,\n    listed_at TEXT NOT NULL,\n    notes TEXT,\n    rank INTEGER NOT NULL DEFAULT 0,\n    list_item_id INTEGER,\n    PRIMARY KEY(backend_id, item_media_type)\n)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_favourite_items_listed_at");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_favourite_items_listed_at ON favourite_items (listed_at)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_favourite_items_item_media_type");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_favourite_items_item_media_type ON favourite_items (item_media_type)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_favourite_items_rank");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_favourite_items_rank ON favourite_items (rank)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS hidden_items (\n    section TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    backend_id TEXT NOT NULL,\n    season_number INTEGER NOT NULL,\n    hidden_at TEXT NOT NULL,\n    updated_at INTEGER NOT NULL,\n    rating REAL DEFAULT NULL,\n    PRIMARY KEY(section, media_type, backend_id, season_number)\n)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_hidden_items_section_media_type");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_hidden_items_section_media_type ON hidden_items (section, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_hidden_items_backend_id ON hidden_items (backend_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_hidden_items_section_backend_id ON hidden_items (section, backend_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS notes (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    backend_note_id TEXT,\n    media_type TEXT NOT NULL,\n    backend_id TEXT NOT NULL,\n    season_number INTEGER NOT NULL DEFAULT -1,\n    episode_number INTEGER NOT NULL DEFAULT -1,\n    note_text TEXT NOT NULL,\n    created_at TEXT,\n    updated_at TEXT,\n    local_updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_notes_media_type_backend_id_season_number_episode_number ON notes (media_type, backend_id, season_number, episode_number)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_notes_backend_note_id ON notes (backend_note_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS shown_notifications (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    media_type TEXT NOT NULL,\n    backend_id TEXT NOT NULL,\n    season_number INTEGER,\n    episode_number INTEGER,\n    shown_at TEXT NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_shown_notifications_media_type_backend_id_season_number_episode_number ON shown_notifications (media_type, backend_id, season_number, episode_number)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS sync_queue (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    operation_type TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    backend_id TEXT NOT NULL,\n    season_number INTEGER,\n    episode_number INTEGER,\n    payload TEXT,\n    rated_at TEXT,\n    listed_at TEXT,\n    watched_at TEXT,\n    created_at INTEGER NOT NULL,\n    retry_count INTEGER NOT NULL DEFAULT 0,\n    last_error TEXT,\n    hidden_section TEXT,\n    note_text TEXT,\n    backend_note_id TEXT,\n    owner_slug TEXT\n)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_sync_queue_created_at");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_sync_queue_created_at ON sync_queue (created_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_sync_queue_operation_type_media_type_backend_id ON sync_queue (operation_type, media_type, backend_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS watch_history (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    backend_history_id TEXT NOT NULL,\n    watched_at TEXT NOT NULL,\n    media_action TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    media_backend_id TEXT NOT NULL,\n    media_tmdb_id INTEGER,\n    media_title TEXT,\n    media_year INTEGER,\n    show_backend_id TEXT,\n    show_title TEXT,\n    season_number INTEGER,\n    episode_number INTEGER,\n    runtime INTEGER,\n    still_url TEXT,\n    show_tmdb_id INTEGER,\n    watched_hour INTEGER,\n    watched_day_of_week INTEGER\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_watch_history_backend_history_id ON watch_history (backend_history_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_watch_history_watched_at");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_watched_at ON watch_history (watched_at)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_watch_history_media_type_watched_at");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_media_type_watched_at ON watch_history (media_type, watched_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_media_backend_id_media_type ON watch_history (media_backend_id, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_show_backend_id ON watch_history (show_backend_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_watch_history_watched_hour");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_watched_hour ON watch_history (watched_hour)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_watch_history_watched_day_of_week");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_watch_history_watched_day_of_week ON watch_history (watched_day_of_week)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS media_cache (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    backend_id TEXT NOT NULL,\n    tmdb_id INTEGER,\n    imdb_id TEXT,\n    tvdb_id INTEGER,\n    media_type TEXT NOT NULL,\n    title TEXT NOT NULL,\n    year INTEGER,\n    overview TEXT,\n    network TEXT,\n    release_date TEXT,\n    first_aired TEXT,\n    poster_url TEXT,\n    fanart_url TEXT,\n    runtime INTEGER,\n    genres TEXT,\n    certification TEXT,\n    poster_colors TEXT,\n    cached_at INTEGER NOT NULL,\n    updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_media_cache_backend_id_media_type ON media_cache (backend_id, media_type)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_media_cache_tmdb_id");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_media_cache_tmdb_id ON media_cache (tmdb_id)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_media_cache_imdb_id");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_media_cache_imdb_id ON media_cache (imdb_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS local_lists (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    local_id TEXT NOT NULL,\n    backend_id TEXT,\n    slug TEXT,\n    name TEXT NOT NULL,\n    description TEXT,\n    privacy TEXT NOT NULL DEFAULT 'private',\n    display_numbers INTEGER NOT NULL DEFAULT 0,\n    allow_comments INTEGER NOT NULL DEFAULT 1,\n    sort_by TEXT NOT NULL DEFAULT 'rank',\n    sort_how TEXT NOT NULL DEFAULT 'asc',\n    share_link TEXT,\n    item_count INTEGER NOT NULL DEFAULT 0,\n    created_at TEXT NOT NULL,\n    updated_at TEXT NOT NULL\n)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_local_lists_local_id");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_local_lists_local_id ON local_lists (local_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_lists_backend_id ON local_lists (backend_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS local_list_items (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    list_local_id TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    backend_id TEXT NOT NULL,\n    title TEXT NOT NULL,\n    poster_url TEXT,\n    year INTEGER,\n    overview TEXT,\n    rating REAL,\n    release_date TEXT,\n    season_number INTEGER,\n    episode_number INTEGER,\n    listed_at TEXT NOT NULL,\n    rank INTEGER NOT NULL DEFAULT 0,\n    list_item_id INTEGER,\n    imdb_id TEXT,\n    tmdb_id INTEGER,\n    slug TEXT,\n    tvdb_id INTEGER,\n    FOREIGN KEY(list_local_id) REFERENCES local_lists(local_id) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_local_list_items_list_local_id");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_list_items_list_local_id ON local_list_items (list_local_id)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_local_list_items_list_local_id_media_type_backend_id ON local_list_items (list_local_id, media_type, backend_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS liked_lists (\n    list_backend_id TEXT NOT NULL,\n    owner_slug TEXT NOT NULL,\n    owner_username TEXT,\n    list_name TEXT NOT NULL,\n    list_slug TEXT,\n    description TEXT,\n    privacy TEXT,\n    item_count INTEGER NOT NULL,\n    preview_items_json TEXT,\n    liked_at TEXT NOT NULL,\n    list_updated_at TEXT,\n    PRIMARY KEY(list_backend_id)\n)");
                qt.u(bjdVar, "INSERT INTO movies (id, backend_id, tmdb_id, imdb_id, slug, title, year, watch_state,\n    user_rating, watched_at, watchlisted_at, rated_at, updated_at, runtime, rating,\n    release_date, metadata_refreshed_at, plays)\nSELECT id, CAST(trakt_id AS TEXT), tmdb_id, imdb_id, slug, title, year, watch_state,\n    user_rating, watched_at, watchlisted_at, rated_at, updated_at, runtime, rating,\n    release_date, metadata_refreshed_at, plays\nFROM movies_old");
                qt.u(bjdVar, "INSERT INTO shows (id, backend_id, tmdb_id, imdb_id, tvdb_id, slug, title, year,\n    first_aired, is_in_watchlist, user_rating, aired_episodes, completed_episodes,\n    specials_completed, last_watched_at, watchlisted_at, rated_at, backend_last_updated_at,\n    updated_at, metadata_refreshed_at, seasons_refreshed_at, runtime, rating, plays)\nSELECT id, CAST(trakt_id AS TEXT), tmdb_id, imdb_id, tvdb_id, slug, title, year,\n    first_aired, is_in_watchlist, user_rating, aired_episodes, completed_episodes,\n    specials_completed, last_watched_at, watchlisted_at, rated_at, trakt_last_updated_at,\n    updated_at, metadata_refreshed_at, seasons_refreshed_at, runtime, rating, plays\nFROM shows_old");
                qt.u(bjdVar, "INSERT INTO seasons (id, show_backend_id, season_number, backend_id, tmdb_id,\n    aired_episodes, completed_episodes, is_in_watchlist, watchlisted_at, last_watched_at,\n    user_rating, rated_at)\nSELECT id, CAST(show_trakt_id AS TEXT), season_number,\n    CASE WHEN trakt_id IS NULL THEN NULL ELSE CAST(trakt_id AS TEXT) END,\n    tmdb_id, aired_episodes, completed_episodes, is_in_watchlist, watchlisted_at,\n    last_watched_at, user_rating, rated_at\nFROM seasons_old");
                qt.u(bjdVar, "INSERT INTO episodes (id, show_backend_id, season_number, episode_number, backend_id,\n    tmdb_id, imdb_id, first_aired, title, is_watched, watched_at, user_rating, rated_at,\n    runtime, rating, plays)\nSELECT id, CAST(show_trakt_id AS TEXT), season_number, episode_number,\n    CASE WHEN trakt_id IS NULL THEN NULL ELSE CAST(trakt_id AS TEXT) END,\n    tmdb_id, imdb_id, first_aired, title, is_watched, watched_at, user_rating, rated_at,\n    runtime, rating, plays\nFROM episodes_old");
                qt.u(bjdVar, "INSERT INTO collected_items (backend_id, item_media_type, collected_at, updated_at,\n    collected_episode_count, collected_season_count)\nSELECT CAST(trakt_id AS TEXT), item_media_type, collected_at, updated_at,\n    collected_episode_count, collected_season_count\nFROM collected_items_old");
                qt.u(bjdVar, "INSERT INTO favourite_items (backend_id, item_media_type, listed_at, notes, rank, list_item_id)\nSELECT CAST(trakt_id AS TEXT), item_media_type, listed_at, notes, rank, list_item_id\nFROM favourite_items_old");
                qt.u(bjdVar, "INSERT INTO hidden_items (section, media_type, backend_id, season_number, hidden_at,\n    updated_at, rating)\nSELECT section, media_type, CAST(trakt_id AS TEXT), season_number, hidden_at,\n    updated_at, rating\nFROM hidden_items_old");
                qt.u(bjdVar, "INSERT INTO notes (id, backend_note_id, media_type, backend_id, season_number,\n    episode_number, note_text, created_at, updated_at, local_updated_at)\nSELECT id,\n    CASE WHEN trakt_note_id IS NULL THEN NULL ELSE CAST(trakt_note_id AS TEXT) END,\n    media_type, CAST(trakt_id AS TEXT), season_number,\n    episode_number, note_text, created_at, updated_at, local_updated_at\nFROM notes_old");
                qt.u(bjdVar, "INSERT INTO shown_notifications (id, media_type, backend_id, season_number,\n    episode_number, shown_at)\nSELECT id, media_type, CAST(trakt_id AS TEXT), season_number,\n    episode_number, shown_at\nFROM shown_notifications_old");
                qt.u(bjdVar, "INSERT INTO sync_queue (id, operation_type, media_type, backend_id, season_number,\n    episode_number, payload, rated_at, listed_at, watched_at, created_at, retry_count,\n    last_error, hidden_section, note_text, backend_note_id, owner_slug)\nSELECT id, operation_type, media_type, CAST(trakt_id AS TEXT), season_number,\n    episode_number, payload, rated_at, listed_at, watched_at, created_at, retry_count,\n    last_error, hidden_section, note_text,\n    CASE WHEN trakt_note_id IS NULL THEN NULL ELSE CAST(trakt_note_id AS TEXT) END,\n    owner_slug\nFROM sync_queue_old");
                qt.u(bjdVar, "INSERT INTO watch_history (id, backend_history_id, watched_at, media_action, media_type,\n    media_backend_id, media_tmdb_id, media_title, media_year, show_backend_id, show_title,\n    season_number, episode_number, runtime, still_url, show_tmdb_id, watched_hour,\n    watched_day_of_week)\nSELECT id,\n    CASE WHEN trakt_history_id < 0 THEN 'local_' || ABS(trakt_history_id) ELSE CAST(trakt_history_id AS TEXT) END,\n    watched_at, media_action, media_type,\n    CAST(media_trakt_id AS TEXT), media_tmdb_id, media_title, media_year,\n    CASE WHEN show_trakt_id IS NULL THEN NULL ELSE CAST(show_trakt_id AS TEXT) END,\n    show_title, season_number, episode_number, runtime, still_url, show_tmdb_id,\n    watched_hour, watched_day_of_week\nFROM watch_history_old");
                qt.u(bjdVar, "INSERT INTO media_cache (id, backend_id, tmdb_id, imdb_id, tvdb_id, media_type, title,\n    year, overview, network, release_date, first_aired, poster_url, fanart_url, runtime,\n    genres, certification, poster_colors, cached_at, updated_at)\nSELECT id, CAST(trakt_id AS TEXT), tmdb_id, imdb_id, tvdb_id, media_type, title,\n    year, overview, network, release_date, first_aired, poster_url, fanart_url, runtime,\n    genres, certification, poster_colors, cached_at, updated_at\nFROM media_cache_old");
                qt.u(bjdVar, "INSERT INTO local_lists (id, local_id, backend_id, slug, name, description, privacy,\n    display_numbers, allow_comments, sort_by, sort_how, share_link, item_count,\n    created_at, updated_at)\nSELECT id, local_id,\n    CASE WHEN trakt_id IS NULL THEN NULL ELSE CAST(trakt_id AS TEXT) END,\n    slug, name, description, privacy,\n    display_numbers, allow_comments, sort_by, sort_how, share_link, item_count,\n    created_at, updated_at\nFROM local_lists_old");
                qt.u(bjdVar, "INSERT INTO local_list_items (id, list_local_id, media_type, backend_id, title,\n    poster_url, year, overview, rating, release_date, season_number, episode_number,\n    listed_at, rank, list_item_id, imdb_id, tmdb_id, slug, tvdb_id)\nSELECT id, list_local_id, media_type, CAST(trakt_id AS TEXT), title,\n    poster_url, year, overview, rating, release_date, season_number, episode_number,\n    listed_at, rank, list_item_id, imdb_id, tmdb_id, slug, tvdb_id\nFROM local_list_items_old");
                qt.u(bjdVar, "INSERT INTO liked_lists (list_backend_id, owner_slug, owner_username, list_name,\n    list_slug, description, privacy, item_count, preview_items_json, liked_at,\n    list_updated_at)\nSELECT CAST(list_trakt_id AS TEXT), owner_slug, owner_username, list_name,\n    list_slug, description, privacy, item_count, preview_items_json, liked_at,\n    list_updated_at\nFROM liked_lists_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS episodes_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS seasons_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS shows_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS movies_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS collected_items_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS favourite_items_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS hidden_items_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS notes_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS shown_notifications_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS sync_queue_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS watch_history_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS media_cache_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS local_list_items_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS local_lists_old");
                qt.u(bjdVar, "DROP TABLE IF EXISTS liked_lists_old");
                break;
            case 10:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS custom_media_images (\n    id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,\n    media_type TEXT NOT NULL,\n    tmdb_id INTEGER NOT NULL,\n    custom_poster_url TEXT,\n    custom_backdrop_url TEXT,\n    updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_custom_media_images_media_type_tmdb_id ON custom_media_images (media_type, tmdb_id)");
                qt.u(bjdVar, "DELETE FROM watch_history\nWHERE media_type = 'movie'\n  AND backend_history_id NOT LIKE 'local_%'\n  AND media_backend_id IN (\n    SELECT backend_id FROM movies\n    WHERE watch_state = 'DEFAULT' AND plays > 0\n  )");
                qt.u(bjdVar, "UPDATE movies SET plays = 0\nWHERE watch_state = 'DEFAULT' AND plays > 0");
                qt.u(bjdVar, "DELETE FROM watch_history\nWHERE show_backend_id IS NOT NULL\n  AND backend_history_id NOT LIKE 'local_%'\n  AND show_backend_id IN (\n    SELECT s.backend_id FROM shows s\n    WHERE s.plays > 0\n      AND NOT EXISTS (\n        SELECT 1 FROM episodes e\n        WHERE e.show_backend_id = s.backend_id\n          AND e.is_watched = 1\n      )\n  )");
                qt.u(bjdVar, "UPDATE shows\nSET plays = 0, specials_completed = 0\nWHERE plays > 0\n  AND NOT EXISTS (\n    SELECT 1 FROM episodes e\n    WHERE e.show_backend_id = shows.backend_id\n      AND e.is_watched = 1\n  )");
                qt.u(bjdVar, "CREATE TABLE liked_lists_new (\n    list_backend_id TEXT NOT NULL,\n    owner_slug TEXT NOT NULL,\n    owner_username TEXT,\n    list_name TEXT NOT NULL,\n    list_slug TEXT,\n    description TEXT,\n    privacy TEXT,\n    item_count INTEGER NOT NULL,\n    liked_at TEXT NOT NULL,\n    list_updated_at TEXT,\n    poster_urls TEXT,\n    PRIMARY KEY(list_backend_id)\n)");
                qt.u(bjdVar, "INSERT INTO liked_lists_new (\n    list_backend_id, owner_slug, owner_username, list_name, list_slug,\n    description, privacy, item_count, liked_at, list_updated_at\n) SELECT\n    list_backend_id, owner_slug, owner_username, list_name, list_slug,\n    description, privacy, item_count, liked_at, list_updated_at\nFROM liked_lists");
                qt.u(bjdVar, "DROP TABLE liked_lists");
                qt.u(bjdVar, "ALTER TABLE liked_lists_new RENAME TO liked_lists");
                qt.u(bjdVar, "ALTER TABLE episodes ADD COLUMN episode_type TEXT");
                qt.u(bjdVar, "UPDATE shows\nSET seasons_refreshed_at = NULL\nWHERE (COALESCE(completed_episodes, 0) + COALESCE(specials_completed, 0)) > 0\n   OR is_in_watchlist = 1");
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN status TEXT DEFAULT NULL");
                break;
            case 11:
                qt.u(bjdVar, "PRAGMA defer_foreign_keys = ON");
                qt.u(bjdVar, "ALTER TABLE episodes RENAME TO episodes_old");
                qt.u(bjdVar, "ALTER TABLE seasons RENAME TO seasons_old");
                qt.u(bjdVar, "ALTER TABLE shows RENAME TO shows_old");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_shows_backend_id");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_shows_tmdb_id");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_shows_imdb_id");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_shows_is_in_watchlist");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_seasons_show_backend_id_season_number");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_seasons_backend_id");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_episodes_show_backend_id_season_number_episode_number");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_episodes_show_backend_id_season_number");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_episodes_backend_id");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_episodes_show_backend_id_is_watched");
                qt.u(bjdVar, "CREATE TABLE shows (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    backend_id TEXT NOT NULL,\n    tmdb_id INTEGER,\n    imdb_id TEXT,\n    tvdb_id INTEGER,\n    slug TEXT,\n    title TEXT NOT NULL,\n    year INTEGER,\n    first_aired TEXT,\n    is_in_watchlist INTEGER NOT NULL,\n    user_rating INTEGER,\n    aired_episodes INTEGER,\n    completed_episodes INTEGER,\n    specials_completed INTEGER NOT NULL,\n    last_watched_at TEXT,\n    watchlisted_at TEXT,\n    rated_at TEXT,\n    backend_last_updated_at TEXT,\n    updated_at INTEGER NOT NULL,\n    metadata_refreshed_at INTEGER,\n    runtime INTEGER,\n    rating REAL,\n    plays INTEGER NOT NULL DEFAULT 0,\n    status TEXT\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX index_shows_backend_id ON shows (backend_id)");
                qt.u(bjdVar, "CREATE INDEX index_shows_tmdb_id ON shows (tmdb_id)");
                qt.u(bjdVar, "CREATE INDEX index_shows_imdb_id ON shows (imdb_id)");
                qt.u(bjdVar, "CREATE INDEX index_shows_is_in_watchlist ON shows (is_in_watchlist)");
                qt.u(bjdVar, "CREATE TABLE seasons (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    show_backend_id TEXT NOT NULL,\n    season_number INTEGER NOT NULL,\n    backend_id TEXT,\n    tmdb_id INTEGER,\n    aired_episodes INTEGER,\n    completed_episodes INTEGER,\n    is_in_watchlist INTEGER NOT NULL,\n    watchlisted_at TEXT,\n    last_watched_at TEXT,\n    user_rating INTEGER,\n    rated_at TEXT,\n    FOREIGN KEY(show_backend_id) REFERENCES shows(backend_id) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX index_seasons_show_backend_id_season_number ON seasons (show_backend_id, season_number)");
                qt.u(bjdVar, "CREATE INDEX index_seasons_backend_id ON seasons (backend_id)");
                qt.u(bjdVar, "CREATE TABLE episodes (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    show_backend_id TEXT NOT NULL,\n    season_number INTEGER NOT NULL,\n    episode_number INTEGER NOT NULL,\n    backend_id TEXT,\n    tmdb_id INTEGER,\n    imdb_id TEXT,\n    first_aired TEXT,\n    title TEXT,\n    is_watched INTEGER NOT NULL,\n    watched_at TEXT,\n    user_rating INTEGER,\n    rated_at TEXT,\n    runtime INTEGER,\n    rating REAL,\n    plays INTEGER NOT NULL DEFAULT 0,\n    episode_type TEXT,\n    FOREIGN KEY(show_backend_id, season_number) REFERENCES seasons(show_backend_id, season_number) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX index_episodes_show_backend_id_season_number_episode_number ON episodes (show_backend_id, season_number, episode_number)");
                qt.u(bjdVar, "CREATE INDEX index_episodes_show_backend_id_season_number ON episodes (show_backend_id, season_number)");
                qt.u(bjdVar, "CREATE INDEX index_episodes_backend_id ON episodes (backend_id)");
                qt.u(bjdVar, "CREATE INDEX index_episodes_show_backend_id_is_watched ON episodes (show_backend_id, is_watched)");
                qt.u(bjdVar, "INSERT INTO shows (\n    id, backend_id, tmdb_id, imdb_id, tvdb_id, slug, title, year,\n    first_aired, is_in_watchlist, user_rating, aired_episodes,\n    completed_episodes, specials_completed, last_watched_at,\n    watchlisted_at, rated_at, backend_last_updated_at, updated_at,\n    metadata_refreshed_at, runtime, rating, plays, status\n) SELECT\n    id, backend_id, tmdb_id, imdb_id, tvdb_id, slug, title, year,\n    first_aired, is_in_watchlist, user_rating, aired_episodes,\n    completed_episodes, specials_completed, last_watched_at,\n    watchlisted_at, rated_at, backend_last_updated_at, updated_at,\n    metadata_refreshed_at, runtime, rating, plays, status\nFROM shows_old");
                qt.u(bjdVar, "INSERT INTO seasons SELECT * FROM seasons_old");
                qt.u(bjdVar, "INSERT INTO episodes SELECT * FROM episodes_old");
                qt.u(bjdVar, "DROP TABLE episodes_old");
                qt.u(bjdVar, "DROP TABLE seasons_old");
                qt.u(bjdVar, "DROP TABLE shows_old");
                break;
            case 12:
                qt.u(bjdVar, "ALTER TABLE media_cache RENAME TO media_cache_old");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_media_cache_backend_id_media_type");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_media_cache_tmdb_id");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_media_cache_imdb_id");
                qt.u(bjdVar, "CREATE TABLE media_cache (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    backend_id TEXT NOT NULL,\n    tmdb_id INTEGER,\n    imdb_id TEXT,\n    tvdb_id INTEGER,\n    media_type TEXT NOT NULL,\n    title TEXT,\n    year INTEGER,\n    overview TEXT,\n    network TEXT,\n    release_date TEXT,\n    first_aired TEXT,\n    poster_url TEXT,\n    fanart_url TEXT,\n    runtime INTEGER,\n    genres TEXT,\n    certification TEXT,\n    poster_colors TEXT,\n    cached_at INTEGER NOT NULL,\n    updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_media_cache_backend_id_media_type ON media_cache (backend_id, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_media_cache_tmdb_id ON media_cache (tmdb_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_media_cache_imdb_id ON media_cache (imdb_id)");
                qt.u(bjdVar, "INSERT INTO media_cache (\n    id, backend_id, tmdb_id, imdb_id, tvdb_id, media_type,\n    title, year, overview, network, release_date, first_aired,\n    poster_url, fanart_url, runtime, genres, certification,\n    poster_colors, cached_at, updated_at\n)\nSELECT\n    id, backend_id, tmdb_id, imdb_id, tvdb_id, media_type,\n    title, year, overview, network, release_date, first_aired,\n    poster_url, fanart_url, runtime, genres, certification,\n    poster_colors, cached_at, updated_at\nFROM media_cache_old");
                qt.u(bjdVar, "DROP TABLE media_cache_old");
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN is_anime INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN external_ids_json TEXT");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_is_anime ON shows (is_anime)");
                qt.u(bjdVar, "ALTER TABLE seasons ADD COLUMN tvdb_id TEXT");
                qt.u(bjdVar, "ALTER TABLE episodes ADD COLUMN tvdb_id TEXT");
                break;
            case 14:
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN anime_type TEXT");
                qt.u(bjdVar, "UPDATE shows SET metadata_refreshed_at = NULL WHERE is_anime = 1");
                break;
            case 15:
                qt.u(bjdVar, "ALTER TABLE sync_queue ADD COLUMN is_rewatch INTEGER NOT NULL DEFAULT 0");
                break;
            case 16:
                qt.u(bjdVar, "ALTER TABLE episodes ADD COLUMN still_url TEXT");
                break;
            case 17:
                qt.u(bjdVar, "UPDATE credits SET updated_at = 0\nWHERE media_type = 'show'\nOR (media_type = 'movie' AND tmdb_id IN (\n    SELECT tmdb_id FROM credits\n    WHERE credit_type = 'cast' AND media_type = 'movie'\n    GROUP BY tmdb_id\n    HAVING COUNT(*) >= 20\n))");
                break;
            case 18:
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN english_title TEXT");
                qt.u(bjdVar, "UPDATE shows SET metadata_refreshed_at = NULL WHERE is_anime = 1");
                break;
            case 19:
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN airs_timezone TEXT");
                qt.u(bjdVar, "UPDATE episodes\nSET first_aired = strftime('%Y-%m-%dT%H:%M:%SZ', first_aired)\nWHERE first_aired LIKE '%T%'\n  AND first_aired NOT LIKE '%Z'\n  AND strftime('%Y-%m-%dT%H:%M:%SZ', first_aired) IS NOT NULL");
                break;
            case 20:
                qt.u(bjdVar, "ALTER TABLE sync_queue ADD COLUMN hidden_section TEXT");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS hidden_items (\n    section TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    trakt_id INTEGER NOT NULL,\n    season_number INTEGER NOT NULL,\n    hidden_at TEXT NOT NULL,\n    updated_at INTEGER NOT NULL,\n    rating REAL DEFAULT NULL,\n    PRIMARY KEY(section, media_type, trakt_id, season_number)\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_hidden_items_section_media_type ON hidden_items (section, media_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_hidden_items_trakt_id ON hidden_items (trakt_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_hidden_items_section_trakt_id ON hidden_items (section, trakt_id)");
                break;
            case 21:
                qt.u(bjdVar, "ALTER TABLE local_list_items ADD COLUMN parent_show_backend_id TEXT");
                qt.u(bjdVar, "ALTER TABLE local_list_items ADD COLUMN parent_show_tmdb_id INTEGER");
                qt.u(bjdVar, "ALTER TABLE local_list_items ADD COLUMN parent_show_title TEXT");
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL WHERE category = 'PERSONAL_LISTS'");
                qt.u(bjdVar, "UPDATE local_lists SET updated_at = ''");
                break;
            case 22:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `movie_release_dates` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `iso_3166_1` TEXT NOT NULL, `type` INTEGER, `release_date` TEXT NOT NULL)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_movie_release_dates_tmdb_id_media_type_iso_3166_1` ON `movie_release_dates` (`tmdb_id`, `media_type`, `iso_3166_1`)");
                qt.u(bjdVar, "UPDATE credits SET updated_at = 0 WHERE media_type = 'movie'");
                break;
            case 23:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `smart_lists` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `local_id` TEXT NOT NULL,\n    `backend_id` TEXT,\n    `rank` INTEGER NOT NULL,\n    `name` TEXT NOT NULL,\n    `section` TEXT NOT NULL,\n    `path` TEXT NOT NULL,\n    `query` TEXT NOT NULL,\n    `updated_at` TEXT NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_smart_lists_local_id` ON `smart_lists` (`local_id`)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_smart_lists_backend_id` ON `smart_lists` (`backend_id`)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `user_comments` (\n    `comment_id` INTEGER NOT NULL,\n    `parent_id` INTEGER NOT NULL,\n    `comment_text` TEXT NOT NULL,\n    `spoiler` INTEGER NOT NULL,\n    `review` INTEGER NOT NULL,\n    `user_rating` INTEGER,\n    `likes` INTEGER NOT NULL,\n    `reply_count` INTEGER NOT NULL,\n    `language` TEXT,\n    `created_at` TEXT NOT NULL,\n    `updated_at` TEXT NOT NULL,\n    `item_type` TEXT NOT NULL,\n    `item_trakt_id` INTEGER NOT NULL,\n    `item_title` TEXT,\n    `item_year` INTEGER,\n    `tmdb_id` INTEGER,\n    `show_trakt_id` INTEGER,\n    `show_title` TEXT,\n    `season_number` INTEGER,\n    `episode_number` INTEGER,\n    `episode_title` TEXT,\n    `list_slug` TEXT,\n    `list_owner_slug` TEXT,\n    `poster_url` TEXT,\n    PRIMARY KEY(`comment_id`)\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_user_comments_item_type` ON `user_comments` (`item_type`)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_user_comments_created_at` ON `user_comments` (`created_at`)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `friend_activity_items` (\n    `owner_slug` TEXT NOT NULL,\n    `history_id` INTEGER NOT NULL,\n    `user_slug` TEXT NOT NULL,\n    `username` TEXT NOT NULL,\n    `display_name` TEXT,\n    `avatar_url` TEXT,\n    `is_friend` INTEGER NOT NULL,\n    `watched_at` TEXT NOT NULL,\n    `fetched_at` INTEGER NOT NULL,\n    `payload` TEXT NOT NULL,\n    PRIMARY KEY(`owner_slug`, `history_id`)\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_friend_activity_items_owner_slug_watched_at` ON `friend_activity_items` (`owner_slug`, `watched_at`)");
                qt.u(bjdVar, "ALTER TABLE `watch_history` ADD COLUMN `created_at` INTEGER NOT NULL DEFAULT 0");
                break;
            case 24:
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN watchlist_remote_confirmed INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN rating_remote_confirmed INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE movies ADD COLUMN watchlist_remote_confirmed INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE movies ADD COLUMN rating_remote_confirmed INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE seasons ADD COLUMN rating_remote_confirmed INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE episodes ADD COLUMN rating_remote_confirmed INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE collected_items ADD COLUMN remote_confirmed INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE hidden_items ADD COLUMN remote_confirmed INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE favourite_items ADD COLUMN remote_confirmed INTEGER NOT NULL DEFAULT 0");
                break;
            case 25:
                qt.u(bjdVar, "ALTER TABLE episodes ADD COLUMN watched_remote_confirmed INTEGER NOT NULL DEFAULT 0");
                break;
            case 26:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `provider_catalog` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `country_code` TEXT NOT NULL,\n    `media_type` TEXT NOT NULL,\n    `provider_id` INTEGER NOT NULL,\n    `provider_name` TEXT NOT NULL,\n    `logo_path` TEXT,\n    `display_priority` INTEGER NOT NULL,\n    `updated_at` INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_provider_catalog_country_code_media_type_provider_id` ON `provider_catalog` (`country_code`, `media_type`, `provider_id`)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `availability_notifications` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `tmdb_id` INTEGER NOT NULL,\n    `media_type` TEXT NOT NULL,\n    `monetization` TEXT NOT NULL,\n    `provider_id` INTEGER NOT NULL,\n    `country_code` TEXT NOT NULL,\n    `shown_at` TEXT NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_availability_notifications_tmdb_id_media_type_monetization_provider_id_country_code` ON `availability_notifications` (`tmdb_id`, `media_type`, `monetization`, `provider_id`, `country_code`)");
                break;
            case 27:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `comment_reactions` (\n    `comment_id` INTEGER NOT NULL,\n    `reaction_type` TEXT NOT NULL DEFAULT 'like',\n    `reacted_at` TEXT NOT NULL,\n    PRIMARY KEY(`comment_id`)\n)");
                qt.u(bjdVar, "INSERT OR IGNORE INTO `comment_reactions` (`comment_id`, `reaction_type`, `reacted_at`)\nSELECT `comment_id`, 'like', `liked_at` FROM `liked_comments`");
                qt.u(bjdVar, "DROP TABLE `liked_comments`");
                break;
            case 28:
                qt.u(bjdVar, "ALTER TABLE movies ADD COLUMN plays INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN plays INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE episodes ADD COLUMN plays INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "UPDATE shows SET trakt_last_updated_at = NULL WHERE last_watched_at IS NOT NULL");
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL WHERE category = 'MOVIES_WATCHED'");
                break;
            default:
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_episodes_first_aired` ON `episodes` (`first_aired`)");
                break;
        }
    }
}
