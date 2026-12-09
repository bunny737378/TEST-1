package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class em9 extends am9 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em9(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // defpackage.am9
    public final void a(bjd bjdVar) {
        switch (this.c) {
            case 0:
                qt.u(bjdVar, "UPDATE shows SET last_watched_at = (\n    SELECT COALESCE(\n        MAX(CASE WHEN e.watched_at != 'unknown' AND e.watched_at NOT LIKE '1970-01-01%' THEN e.watched_at END),\n        'unknown'\n    )\n    FROM episodes e\n    WHERE e.show_backend_id = shows.backend_id AND e.is_watched = 1\n)\nWHERE last_watched_at IS NULL\nAND EXISTS (SELECT 1 FROM episodes e\n            WHERE e.show_backend_id = shows.backend_id AND e.is_watched = 1)");
                qt.u(bjdVar, "UPDATE seasons SET last_watched_at = 'unknown'\nWHERE last_watched_at IS NULL\nAND EXISTS (SELECT 1 FROM episodes e\n            WHERE e.show_backend_id = seasons.show_backend_id\n            AND e.season_number = seasons.season_number AND e.is_watched = 1)\nAND NOT EXISTS (SELECT 1 FROM episodes e\n                WHERE e.show_backend_id = seasons.show_backend_id\n                AND e.season_number = seasons.season_number AND e.is_watched = 1\n                AND e.watched_at IS NOT NULL AND e.watched_at != 'unknown'\n                AND e.watched_at NOT LIKE '1970-01-01%')");
                break;
            case 1:
                qt.u(bjdVar, "ALTER TABLE custom_media_images ADD COLUMN entity_backend_id TEXT NOT NULL DEFAULT ''");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_custom_media_images_media_type_tmdb_id");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_custom_media_images_media_type_tmdb_id_entity_backend_id ON custom_media_images (media_type, tmdb_id, entity_backend_id)");
                break;
            case 2:
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_episodes_is_watched_watched_at ON episodes (is_watched, watched_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_plays ON shows (plays)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_last_watched_at ON shows (last_watched_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_rated_at ON shows (rated_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_updated_at ON shows (updated_at)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_shows_anime_type ON shows (anime_type)");
                break;
            case 3:
                qt.u(bjdVar, "DROP VIEW IF EXISTS `show_genre_concat`");
                qt.u(bjdVar, "CREATE VIEW `show_genre_concat` AS SELECT tmdb_id, GROUP_CONCAT(genre_name) AS genre_names FROM genres WHERE media_type = 'show' GROUP BY tmdb_id");
                break;
            case 4:
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_history_show_backend_id_season_number_episode_number` ON `watch_history` (`show_backend_id`, `season_number`, `episode_number`)");
                break;
            case 5:
                qt.u(bjdVar, "DELETE FROM watch_history\nWHERE backend_history_id >= 'local_u_' AND backend_history_id < 'local_u`'\n  AND EXISTS (\n    SELECT 1 FROM watch_history t\n    WHERE t.backend_history_id =\n          'local_r_' || substr(watch_history.backend_history_id, 9)\n  )");
                qt.u(bjdVar, "ALTER TABLE watch_history ADD COLUMN provenance TEXT NOT NULL DEFAULT 'UNKNOWN'");
                qt.u(bjdVar, "ALTER TABLE watch_history ADD COLUMN kind TEXT NOT NULL DEFAULT 'PLAY'");
                qt.u(bjdVar, "ALTER TABLE watch_history ADD COLUMN seed_attempts INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "ALTER TABLE watch_history ADD COLUMN last_seed_at INTEGER NOT NULL DEFAULT 0");
                qt.u(bjdVar, "UPDATE watch_history SET\n  provenance = CASE\n    WHEN backend_history_id = ''                            THEN 'UNKNOWN'\n    WHEN backend_history_id LIKE 'local\\_u\\_%'  ESCAPE '\\'  THEN 'UNBOUND'\n    WHEN backend_history_id LIKE 'local\\_r\\_%'  ESCAPE '\\'  THEN 'RESTORED'\n    WHEN backend_history_id LIKE 'local\\_%'     ESCAPE '\\'  THEN 'LOCAL'\n    ELSE 'SYNCED' END,\n  kind = CASE\n    WHEN backend_history_id LIKE 'simkl\\_rw%'           ESCAPE '\\' THEN 'REWATCH'\n    WHEN backend_history_id LIKE 'local\\_u\\_simkl\\_rw%' ESCAPE '\\' THEN 'REWATCH'\n    WHEN backend_history_id LIKE 'local\\_r\\_simkl\\_rw%' ESCAPE '\\' THEN 'REWATCH'\n    ELSE 'PLAY' END");
                break;
            case 6:
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN airs_day TEXT");
                qt.u(bjdVar, "ALTER TABLE shows ADD COLUMN airs_time TEXT");
                qt.u(bjdVar, "ALTER TABLE local_lists ADD COLUMN is_dynamic INTEGER NOT NULL DEFAULT 0");
                break;
            case 7:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS people (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    backend_id TEXT,\n    tmdb_id INTEGER,\n    imdb_id TEXT,\n    slug TEXT,\n    name TEXT NOT NULL,\n    headshot_url TEXT,\n    known_for TEXT\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_people_backend_id ON people (backend_id)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_people_tmdb_id ON people (tmdb_id)");
                qt.u(bjdVar, "DELETE FROM media_cache WHERE media_type = 'PERSON'");
                break;
            case 8:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `person_shows` (\n    `person_tmdb_id` INTEGER NOT NULL,\n    `show_tmdb_id` INTEGER NOT NULL,\n    `episode_count` INTEGER NOT NULL,\n    `last_notified_season` INTEGER,\n    PRIMARY KEY(`person_tmdb_id`, `show_tmdb_id`)\n)");
                break;
            case 9:
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL WHERE category = 'MOVIES_WATCHED'");
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL WHERE category = 'EPISODES_WATCHED'");
                qt.u(bjdVar, "UPDATE shows SET trakt_last_updated_at = NULL WHERE last_watched_at IS NOT NULL");
                break;
            case 10:
                qt.u(bjdVar, "ALTER TABLE `local_list_items` ADD COLUMN `is_anime` INTEGER NOT NULL DEFAULT 0");
                break;
            case 11:
                qt.u(bjdVar, "ALTER TABLE `user_comments` ADD COLUMN `gif_url` TEXT");
                qt.u(bjdVar, "ALTER TABLE `user_comments` ADD COLUMN `gif_width` INTEGER");
                qt.u(bjdVar, "ALTER TABLE `user_comments` ADD COLUMN `gif_height` INTEGER");
                qt.u(bjdVar, "UPDATE sync_metadata SET last_pulled_remote_activity_at = NULL WHERE category = 'MY_COMMENTS'");
                break;
            case 12:
                qt.u(bjdVar, "ALTER TABLE local_list_items RENAME TO local_list_items_old");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_local_list_items_list_local_id");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_local_list_items_list_local_id_media_type_backend_id");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS local_list_items (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    list_local_id TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    backend_id TEXT NOT NULL,\n    title TEXT NOT NULL,\n    poster_url TEXT,\n    year INTEGER,\n    overview TEXT,\n    rating REAL,\n    release_date TEXT,\n    season_number INTEGER,\n    episode_number INTEGER,\n    listed_at TEXT NOT NULL,\n    rank INTEGER NOT NULL,\n    list_item_id TEXT,\n    imdb_id TEXT,\n    tmdb_id INTEGER,\n    slug TEXT,\n    tvdb_id INTEGER,\n    is_anime INTEGER NOT NULL DEFAULT 0,\n    parent_show_backend_id TEXT,\n    parent_show_tmdb_id INTEGER,\n    parent_show_title TEXT,\n    FOREIGN KEY(list_local_id) REFERENCES local_lists(local_id) ON UPDATE NO ACTION ON DELETE CASCADE\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_list_items_list_local_id ON local_list_items (list_local_id)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_local_list_items_list_local_id_media_type_backend_id ON local_list_items (list_local_id, media_type, backend_id)");
                qt.u(bjdVar, "INSERT INTO local_list_items (id, list_local_id, media_type, backend_id, title, poster_url, year,\n    overview, rating, release_date, season_number, episode_number, listed_at, rank, list_item_id,\n    imdb_id, tmdb_id, slug, tvdb_id, is_anime, parent_show_backend_id, parent_show_tmdb_id,\n    parent_show_title)\nSELECT id, list_local_id, media_type, backend_id, title, poster_url, year,\n    overview, rating, release_date, season_number, episode_number, listed_at, rank,\n    CAST(list_item_id AS TEXT),\n    imdb_id, tmdb_id, slug, tvdb_id, is_anime, parent_show_backend_id, parent_show_tmdb_id,\n    parent_show_title\nFROM local_list_items_old");
                qt.u(bjdVar, "DROP TABLE local_list_items_old");
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Iterator it = bn1.O("movies", "shows", "seasons", "episodes").iterator();
                while (it.hasNext()) {
                    qt.u(bjdVar, "ALTER TABLE `" + ((String) it.next()) + "` ADD COLUMN `user_rating_precise` REAL");
                }
                break;
            case 14:
                break;
            case 15:
                qt.u(bjdVar, "UPDATE `shows` SET `metadata_refreshed_at` = NULL");
                break;
            case 16:
                qt.u(bjdVar, "ALTER TABLE `people` ADD COLUMN `birthday` TEXT");
                break;
            case 17:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `seed_ledger` (`rejected` INTEGER NOT NULL, `ledger_key` TEXT NOT NULL, `recorded_at` INTEGER NOT NULL, PRIMARY KEY(`rejected`, `ledger_key`))");
                break;
            case 18:
                qt.u(bjdVar, "ALTER TABLE `local_lists` ADD COLUMN `has_local_order` INTEGER NOT NULL DEFAULT 0");
                break;
            case 19:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `unsynced_item` (`item_key` TEXT NOT NULL, `kind` TEXT NOT NULL, `reason` TEXT NOT NULL, `source` TEXT NOT NULL, `is_movie` INTEGER NOT NULL, `tmdb_id` INTEGER NOT NULL, `title` TEXT NOT NULL, `year` INTEGER, `poster_url` TEXT, `intent_json` TEXT NOT NULL, `override_backend_id` TEXT, `override_is_anime` INTEGER NOT NULL, `attempts` INTEGER NOT NULL, `first_failed_at` INTEGER NOT NULL, `last_failed_at` INTEGER NOT NULL, PRIMARY KEY(`item_key`))");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_unsynced_item_tmdb_id_is_movie` ON `unsynced_item` (`tmdb_id`, `is_movie`)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_unsynced_item_last_failed_at` ON `unsynced_item` (`last_failed_at`)");
                break;
            case 20:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS notes (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    trakt_note_id INTEGER,\n    media_type TEXT NOT NULL,\n    trakt_id INTEGER NOT NULL,\n    season_number INTEGER,\n    episode_number INTEGER,\n    note_text TEXT NOT NULL,\n    created_at TEXT,\n    updated_at TEXT,\n    local_updated_at INTEGER NOT NULL\n)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_notes_media_type_trakt_id_season_number_episode_number ON notes (media_type, trakt_id, season_number, episode_number)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_notes_trakt_note_id ON notes (trakt_note_id)");
                qt.u(bjdVar, "ALTER TABLE sync_queue ADD COLUMN note_text TEXT");
                qt.u(bjdVar, "ALTER TABLE sync_queue ADD COLUMN trakt_note_id INTEGER");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS liked_lists (\n    list_trakt_id INTEGER NOT NULL PRIMARY KEY,\n    owner_slug TEXT NOT NULL,\n    owner_username TEXT,\n    list_name TEXT NOT NULL,\n    list_slug TEXT,\n    description TEXT,\n    privacy TEXT,\n    item_count INTEGER NOT NULL DEFAULT 0,\n    preview_items_json TEXT,\n    liked_at TEXT NOT NULL,\n    list_updated_at TEXT\n)");
                qt.u(bjdVar, "ALTER TABLE sync_queue ADD COLUMN owner_slug TEXT");
                break;
            case 21:
                qt.u(bjdVar, "ALTER TABLE `unsynced_item` ADD COLUMN `override_season` INTEGER");
                qt.u(bjdVar, "ALTER TABLE `unsynced_item` ADD COLUMN `override_episode` INTEGER");
                break;
            case 22:
                qt.u(bjdVar, "ALTER TABLE `local_lists` ADD COLUMN `list_type` TEXT");
                break;
            case 23:
                qt.u(bjdVar, "DELETE FROM local_list_items WHERE list_local_id IN (SELECT local_id FROM local_lists WHERE list_type IN ('auto', 'recommendations', 'recommendation'))");
                break;
            case 24:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `followed_lists` (`list_backend_id` TEXT NOT NULL, `owner_slug` TEXT NOT NULL, `owner_username` TEXT, `list_name` TEXT NOT NULL, `description` TEXT, `privacy` TEXT, `item_count` INTEGER NOT NULL, `followed_at` TEXT NOT NULL, `list_updated_at` TEXT, `poster_urls` TEXT, `new_items` INTEGER NOT NULL DEFAULT 0, `locked_reason` TEXT, `list_type` TEXT, PRIMARY KEY(`list_backend_id`))");
                break;
            case 25:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS social_relationships (\n    relationship_type TEXT NOT NULL,\n    user_slug TEXT NOT NULL,\n    username TEXT NOT NULL,\n    display_name TEXT,\n    avatar_url TEXT,\n    is_vip INTEGER NOT NULL DEFAULT 0,\n    relationship_at TEXT NOT NULL,\n    cached_at INTEGER NOT NULL,\n    PRIMARY KEY(relationship_type, user_slug)\n)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_social_relationships_relationship_type ON social_relationships (relationship_type)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_social_relationships_user_slug ON social_relationships (user_slug)");
                break;
            case 26:
                qt.u(bjdVar, "ALTER TABLE user_settings ADD COLUMN sharing_text_watching TEXT");
                break;
            case 27:
                qt.u(bjdVar, "ALTER TABLE local_list_items RENAME TO local_list_items_old");
                qt.u(bjdVar, "ALTER TABLE local_lists RENAME TO local_lists_old");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS local_lists (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    local_id TEXT NOT NULL,\n    trakt_id INTEGER,\n    slug TEXT,\n    name TEXT NOT NULL,\n    description TEXT,\n    privacy TEXT NOT NULL DEFAULT 'private',\n    display_numbers INTEGER NOT NULL DEFAULT 0,\n    allow_comments INTEGER NOT NULL DEFAULT 1,\n    sort_by TEXT NOT NULL DEFAULT 'rank',\n    sort_how TEXT NOT NULL DEFAULT 'asc',\n    share_link TEXT,\n    item_count INTEGER NOT NULL DEFAULT 0,\n    is_synced INTEGER NOT NULL DEFAULT 0,\n    created_at TEXT NOT NULL,\n    updated_at TEXT NOT NULL\n)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS local_list_items (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    list_local_id TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    trakt_id INTEGER NOT NULL,\n    title TEXT NOT NULL,\n    poster_url TEXT,\n    year INTEGER,\n    overview TEXT,\n    rating REAL,\n    release_date TEXT,\n    season_number INTEGER,\n    episode_number INTEGER,\n    listed_at TEXT NOT NULL,\n    is_synced INTEGER NOT NULL DEFAULT 0,\n    FOREIGN KEY(list_local_id) REFERENCES local_lists(local_id) ON DELETE CASCADE\n)");
                qt.u(bjdVar, "INSERT INTO local_lists (id, local_id, trakt_id, slug, name, description, privacy, display_numbers, allow_comments, sort_by, sort_how, share_link, item_count, is_synced, created_at, updated_at)\nSELECT id, local_id, trakt_id, slug, name, description, privacy, display_numbers, allow_comments, sort_by, sort_how, share_link, item_count, is_synced, created_at, updated_at\nFROM local_lists_old");
                qt.u(bjdVar, "INSERT INTO local_list_items (id, list_local_id, media_type, trakt_id, title, poster_url, year, overview, rating, release_date, season_number, episode_number, listed_at, is_synced)\nSELECT id, list_local_id, media_type, trakt_id, title, poster_url, year, overview, rating, release_date, season_number, episode_number, listed_at, is_synced\nFROM local_list_items_old");
                qt.u(bjdVar, "DROP TABLE local_list_items_old");
                qt.u(bjdVar, "DROP TABLE local_lists_old");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_local_lists_local_id ON local_lists (local_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_lists_trakt_id ON local_lists (trakt_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_lists_is_synced ON local_lists (is_synced)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_list_items_list_local_id ON local_list_items (list_local_id)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_local_list_items_list_local_id_media_type_trakt_id ON local_list_items (list_local_id, media_type, trakt_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_list_items_is_synced ON local_list_items (is_synced)");
                qt.u(bjdVar, "UPDATE sync_metadata\nSET last_pulled_remote_activity_at = NULL\nWHERE category = 'PERSONAL_LISTS'");
                break;
            default:
                qt.u(bjdVar, "ALTER TABLE local_list_items RENAME TO local_list_items_old");
                qt.u(bjdVar, "ALTER TABLE local_lists RENAME TO local_lists_old");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS local_lists (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    local_id TEXT NOT NULL,\n    trakt_id INTEGER,\n    slug TEXT,\n    name TEXT NOT NULL,\n    description TEXT,\n    privacy TEXT NOT NULL,\n    display_numbers INTEGER NOT NULL,\n    allow_comments INTEGER NOT NULL,\n    sort_by TEXT NOT NULL,\n    sort_how TEXT NOT NULL,\n    share_link TEXT,\n    item_count INTEGER NOT NULL,\n    created_at TEXT NOT NULL,\n    updated_at TEXT NOT NULL\n)");
                qt.u(bjdVar, "DROP INDEX IF EXISTS index_local_lists_local_id");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_local_lists_local_id ON local_lists (local_id)");
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS local_list_items (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    list_local_id TEXT NOT NULL,\n    media_type TEXT NOT NULL,\n    trakt_id INTEGER NOT NULL,\n    title TEXT NOT NULL,\n    poster_url TEXT,\n    year INTEGER,\n    overview TEXT,\n    rating REAL,\n    release_date TEXT,\n    season_number INTEGER,\n    episode_number INTEGER,\n    listed_at TEXT NOT NULL,\n    rank INTEGER NOT NULL DEFAULT 0,\n    list_item_id INTEGER,\n    FOREIGN KEY(list_local_id) REFERENCES local_lists(local_id) ON DELETE CASCADE\n)");
                qt.u(bjdVar, "INSERT INTO local_lists (id, local_id, trakt_id, slug, name, description,\n    privacy, display_numbers, allow_comments, sort_by, sort_how, share_link,\n    item_count, created_at, updated_at)\nSELECT id, local_id, trakt_id, slug, name, description, privacy,\n    display_numbers, allow_comments, sort_by, sort_how, share_link,\n    item_count, created_at, updated_at\nFROM local_lists_old");
                qt.u(bjdVar, "INSERT INTO local_list_items (id, list_local_id, media_type, trakt_id, title,\n    poster_url, year, overview, rating, release_date, season_number,\n    episode_number, listed_at, rank, list_item_id)\nSELECT id, list_local_id, media_type, trakt_id, title, poster_url, year,\n    overview, rating, release_date, season_number, episode_number, listed_at,\n    0, NULL\nFROM local_list_items_old");
                qt.u(bjdVar, "DROP TABLE local_list_items_old");
                qt.u(bjdVar, "DROP TABLE local_lists_old");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_lists_trakt_id ON local_lists (trakt_id)");
                qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS index_local_list_items_list_local_id ON local_list_items (list_local_id)");
                qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS index_local_list_items_list_local_id_media_type_trakt_id ON local_list_items (list_local_id, media_type, trakt_id)");
                qt.u(bjdVar, "UPDATE local_list_items SET rank = (\n    SELECT COUNT(*) FROM local_list_items AS inner_item\n    WHERE inner_item.list_local_id = local_list_items.list_local_id\n    AND (inner_item.listed_at < local_list_items.listed_at\n         OR (inner_item.listed_at = local_list_items.listed_at AND inner_item.id < local_list_items.id))\n) + 1");
                qt.u(bjdVar, "UPDATE sync_metadata\nSET last_pulled_remote_activity_at = NULL\nWHERE category = 'PERSONAL_LISTS'");
                qt.u(bjdVar, "UPDATE local_lists SET updated_at = ''");
                break;
        }
    }

    private final void b(bjd bjdVar) {
    }
}
