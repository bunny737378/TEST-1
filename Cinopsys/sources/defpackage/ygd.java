package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ygd {
    public final byte a;
    public final String b;
    public final String c;

    /* JADX WARN: Multi-variable type inference failed */
    public ygd(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public void a(bjd bjdVar) {
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `shows` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `backend_id` TEXT NOT NULL, `tmdb_id` INTEGER, `imdb_id` TEXT, `tvdb_id` INTEGER, `slug` TEXT, `title` TEXT NOT NULL, `english_title` TEXT, `year` INTEGER, `first_aired` TEXT, `airs_timezone` TEXT, `airs_day` TEXT, `airs_time` TEXT, `is_in_watchlist` INTEGER NOT NULL, `is_anime` INTEGER NOT NULL DEFAULT 0, `user_rating` INTEGER, `user_rating_precise` REAL, `aired_episodes` INTEGER, `completed_episodes` INTEGER, `specials_completed` INTEGER NOT NULL, `last_watched_at` TEXT, `watchlisted_at` TEXT, `rated_at` TEXT, `backend_last_updated_at` TEXT, `updated_at` INTEGER NOT NULL, `metadata_refreshed_at` INTEGER, `runtime` INTEGER, `rating` REAL, `plays` INTEGER NOT NULL DEFAULT 0, `status` TEXT, `anime_type` TEXT, `external_ids_json` TEXT, `watchlist_remote_confirmed` INTEGER NOT NULL DEFAULT 0, `rating_remote_confirmed` INTEGER NOT NULL DEFAULT 0)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_shows_backend_id` ON `shows` (`backend_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_tmdb_id` ON `shows` (`tmdb_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_imdb_id` ON `shows` (`imdb_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_is_in_watchlist` ON `shows` (`is_in_watchlist`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_is_anime` ON `shows` (`is_anime`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_plays` ON `shows` (`plays`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_last_watched_at` ON `shows` (`last_watched_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_rated_at` ON `shows` (`rated_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_updated_at` ON `shows` (`updated_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_shows_anime_type` ON `shows` (`anime_type`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `movies` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `backend_id` TEXT NOT NULL, `tmdb_id` INTEGER, `imdb_id` TEXT, `slug` TEXT, `title` TEXT NOT NULL, `year` INTEGER, `watch_state` TEXT NOT NULL, `user_rating` INTEGER, `user_rating_precise` REAL, `watched_at` TEXT, `watchlisted_at` TEXT, `rated_at` TEXT, `updated_at` INTEGER NOT NULL, `runtime` INTEGER, `rating` REAL, `release_date` TEXT, `metadata_refreshed_at` INTEGER, `plays` INTEGER NOT NULL DEFAULT 0, `watchlist_remote_confirmed` INTEGER NOT NULL DEFAULT 0, `rating_remote_confirmed` INTEGER NOT NULL DEFAULT 0)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_movies_backend_id` ON `movies` (`backend_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_movies_tmdb_id` ON `movies` (`tmdb_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_movies_imdb_id` ON `movies` (`imdb_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_movies_watch_state` ON `movies` (`watch_state`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `seasons` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `show_backend_id` TEXT NOT NULL, `season_number` INTEGER NOT NULL, `backend_id` TEXT, `tmdb_id` INTEGER, `aired_episodes` INTEGER, `completed_episodes` INTEGER, `is_in_watchlist` INTEGER NOT NULL, `watchlisted_at` TEXT, `last_watched_at` TEXT, `user_rating` INTEGER, `user_rating_precise` REAL, `rated_at` TEXT, `tvdb_id` TEXT, `rating_remote_confirmed` INTEGER NOT NULL DEFAULT 0, FOREIGN KEY(`show_backend_id`) REFERENCES `shows`(`backend_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_seasons_show_backend_id_season_number` ON `seasons` (`show_backend_id`, `season_number`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_seasons_backend_id` ON `seasons` (`backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `episodes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `show_backend_id` TEXT NOT NULL, `season_number` INTEGER NOT NULL, `episode_number` INTEGER NOT NULL, `backend_id` TEXT, `tmdb_id` INTEGER, `imdb_id` TEXT, `first_aired` TEXT, `title` TEXT, `is_watched` INTEGER NOT NULL, `watched_at` TEXT, `user_rating` INTEGER, `user_rating_precise` REAL, `rated_at` TEXT, `runtime` INTEGER, `rating` REAL, `plays` INTEGER NOT NULL DEFAULT 0, `episode_type` TEXT, `tvdb_id` TEXT, `still_url` TEXT, `rating_remote_confirmed` INTEGER NOT NULL DEFAULT 0, `watched_remote_confirmed` INTEGER NOT NULL DEFAULT 0, FOREIGN KEY(`show_backend_id`, `season_number`) REFERENCES `seasons`(`show_backend_id`, `season_number`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_episodes_show_backend_id_season_number_episode_number` ON `episodes` (`show_backend_id`, `season_number`, `episode_number`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_episodes_show_backend_id_season_number` ON `episodes` (`show_backend_id`, `season_number`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_episodes_backend_id` ON `episodes` (`backend_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_episodes_show_backend_id_is_watched` ON `episodes` (`show_backend_id`, `is_watched`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_episodes_first_aired` ON `episodes` (`first_aired`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_episodes_is_watched_watched_at` ON `episodes` (`is_watched`, `watched_at`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `user_profile` (`id` INTEGER NOT NULL, `user_name` TEXT, `name` TEXT, `slug` TEXT, `is_private` INTEGER NOT NULL, `is_vip` INTEGER NOT NULL, `avatar` TEXT, `cover_image` TEXT, `location` TEXT, `about` TEXT, `gender` TEXT, `age` INTEGER, `timezone` TEXT, `date_format` TEXT, `time_24hr` INTEGER NOT NULL, `joined_at` TEXT, PRIMARY KEY(`id`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `user_stats` (`media_type` TEXT NOT NULL, `plays` INTEGER NOT NULL, `watched` INTEGER NOT NULL, `minutes` INTEGER NOT NULL, `collected` INTEGER NOT NULL, `ratings` INTEGER NOT NULL, `comments` INTEGER NOT NULL, PRIMARY KEY(`media_type`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `last_activity` (`media_type` TEXT NOT NULL, `watched_at` TEXT, `collected_at` TEXT, `rated_at` TEXT, `watchlisted_at` TEXT, `commented_at` TEXT, `hidden_at` TEXT, PRIMARY KEY(`media_type`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `sync_queue` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `operation_type` TEXT NOT NULL, `media_type` TEXT NOT NULL, `backend_id` TEXT NOT NULL, `season_number` INTEGER, `episode_number` INTEGER, `payload` TEXT, `rated_at` TEXT, `listed_at` TEXT, `watched_at` TEXT, `created_at` INTEGER NOT NULL, `retry_count` INTEGER NOT NULL, `last_error` TEXT, `hidden_section` TEXT, `note_text` TEXT, `backend_note_id` TEXT, `owner_slug` TEXT, `is_rewatch` INTEGER NOT NULL DEFAULT 0)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_sync_queue_created_at` ON `sync_queue` (`created_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_sync_queue_operation_type_media_type_backend_id` ON `sync_queue` (`operation_type`, `media_type`, `backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `sync_metadata` (`category` TEXT NOT NULL, `last_pulled_remote_activity_at` TEXT, `last_sync_attempt_at` INTEGER, PRIMARY KEY(`category`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `user_settings` (`id` INTEGER NOT NULL, `list_count_limit` INTEGER NOT NULL, `list_item_count_limit` INTEGER NOT NULL, `watchlist_item_count_limit` INTEGER NOT NULL, `favorites_item_count_limit` INTEGER NOT NULL, `collection_item_count_limit` INTEGER NOT NULL, `can_comment` INTEGER NOT NULL, `can_like` INTEGER NOT NULL, `can_follow` INTEGER NOT NULL, `sharing_text_watching` TEXT, `fetched_at` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `comment_reactions` (`comment_id` INTEGER NOT NULL, `reaction_type` TEXT NOT NULL DEFAULT 'like', `reacted_at` TEXT NOT NULL, PRIMARY KEY(`comment_id`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `media_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `backend_id` TEXT NOT NULL, `tmdb_id` INTEGER, `imdb_id` TEXT, `tvdb_id` INTEGER, `media_type` TEXT NOT NULL, `title` TEXT, `year` INTEGER, `overview` TEXT, `network` TEXT, `release_date` TEXT, `first_aired` TEXT, `poster_url` TEXT, `fanart_url` TEXT, `runtime` INTEGER, `genres` TEXT, `certification` TEXT, `poster_colors` TEXT, `cached_at` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_media_cache_backend_id_media_type` ON `media_cache` (`backend_id`, `media_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_media_cache_tmdb_id` ON `media_cache` (`tmdb_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_media_cache_imdb_id` ON `media_cache` (`imdb_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `local_lists` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `local_id` TEXT NOT NULL, `backend_id` TEXT, `slug` TEXT, `name` TEXT NOT NULL, `description` TEXT, `privacy` TEXT NOT NULL, `display_numbers` INTEGER NOT NULL, `allow_comments` INTEGER NOT NULL, `sort_by` TEXT NOT NULL, `sort_how` TEXT NOT NULL, `share_link` TEXT, `item_count` INTEGER NOT NULL, `created_at` TEXT NOT NULL, `updated_at` TEXT NOT NULL, `is_dynamic` INTEGER NOT NULL DEFAULT 0, `has_local_order` INTEGER NOT NULL DEFAULT 0, `list_type` TEXT, `media_type` TEXT, `show_progress` INTEGER NOT NULL DEFAULT 0)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_local_lists_local_id` ON `local_lists` (`local_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_local_lists_backend_id` ON `local_lists` (`backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `local_list_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `list_local_id` TEXT NOT NULL, `media_type` TEXT NOT NULL, `backend_id` TEXT NOT NULL, `title` TEXT NOT NULL, `poster_url` TEXT, `year` INTEGER, `overview` TEXT, `rating` REAL, `release_date` TEXT, `runtime` INTEGER, `season_number` INTEGER, `episode_number` INTEGER, `listed_at` TEXT NOT NULL, `rank` INTEGER NOT NULL, `list_item_id` TEXT, `imdb_id` TEXT, `tmdb_id` INTEGER, `slug` TEXT, `tvdb_id` INTEGER, `is_anime` INTEGER NOT NULL DEFAULT 0, `parent_show_backend_id` TEXT, `parent_show_tmdb_id` INTEGER, `parent_show_title` TEXT, FOREIGN KEY(`list_local_id`) REFERENCES `local_lists`(`local_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_local_list_items_list_local_id` ON `local_list_items` (`list_local_id`)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_local_list_items_list_local_id_media_type_backend_id` ON `local_list_items` (`list_local_id`, `media_type`, `backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `shown_notifications` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `media_type` TEXT NOT NULL, `backend_id` TEXT NOT NULL, `season_number` INTEGER, `episode_number` INTEGER, `shown_at` TEXT NOT NULL)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_shown_notifications_media_type_backend_id_season_number_episode_number` ON `shown_notifications` (`media_type`, `backend_id`, `season_number`, `episode_number`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `hidden_items` (`section` TEXT NOT NULL, `media_type` TEXT NOT NULL, `backend_id` TEXT NOT NULL, `season_number` INTEGER NOT NULL, `hidden_at` TEXT NOT NULL, `updated_at` INTEGER NOT NULL, `rating` REAL DEFAULT NULL, `remote_confirmed` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`section`, `media_type`, `backend_id`, `season_number`))");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_hidden_items_section_media_type` ON `hidden_items` (`section`, `media_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_hidden_items_backend_id` ON `hidden_items` (`backend_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_hidden_items_section_backend_id` ON `hidden_items` (`section`, `backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `notes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `backend_note_id` TEXT, `media_type` TEXT NOT NULL, `backend_id` TEXT NOT NULL, `season_number` INTEGER NOT NULL, `episode_number` INTEGER NOT NULL, `note_text` TEXT NOT NULL, `created_at` TEXT, `updated_at` TEXT, `local_updated_at` INTEGER NOT NULL)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_notes_media_type_backend_id_season_number_episode_number` ON `notes` (`media_type`, `backend_id`, `season_number`, `episode_number`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_notes_backend_note_id` ON `notes` (`backend_note_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `liked_lists` (`list_backend_id` TEXT NOT NULL, `owner_slug` TEXT NOT NULL, `owner_username` TEXT, `list_name` TEXT NOT NULL, `list_slug` TEXT, `description` TEXT, `privacy` TEXT, `item_count` INTEGER NOT NULL, `liked_at` TEXT NOT NULL, `list_updated_at` TEXT, `poster_urls` TEXT, PRIMARY KEY(`list_backend_id`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `followed_lists` (`list_backend_id` TEXT NOT NULL, `owner_slug` TEXT NOT NULL, `owner_username` TEXT, `list_name` TEXT NOT NULL, `description` TEXT, `privacy` TEXT, `item_count` INTEGER NOT NULL, `followed_at` TEXT NOT NULL, `list_updated_at` TEXT, `poster_urls` TEXT, `new_items` INTEGER NOT NULL DEFAULT 0, `locked_reason` TEXT, `list_type` TEXT, PRIMARY KEY(`list_backend_id`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `social_relationships` (`relationship_type` TEXT NOT NULL, `user_slug` TEXT NOT NULL, `username` TEXT NOT NULL, `display_name` TEXT, `avatar_url` TEXT, `is_vip` INTEGER NOT NULL, `relationship_at` TEXT NOT NULL, `cached_at` INTEGER NOT NULL, PRIMARY KEY(`relationship_type`, `user_slug`))");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_social_relationships_relationship_type` ON `social_relationships` (`relationship_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_social_relationships_user_slug` ON `social_relationships` (`user_slug`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `friend_activity_items` (`owner_slug` TEXT NOT NULL, `history_id` INTEGER NOT NULL, `user_slug` TEXT NOT NULL, `username` TEXT NOT NULL, `display_name` TEXT, `avatar_url` TEXT, `is_friend` INTEGER NOT NULL, `watched_at` TEXT NOT NULL, `fetched_at` INTEGER NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`owner_slug`, `history_id`))");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_friend_activity_items_owner_slug_watched_at` ON `friend_activity_items` (`owner_slug`, `watched_at`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `collected_items` (`backend_id` TEXT NOT NULL, `item_media_type` TEXT NOT NULL, `collected_at` TEXT NOT NULL, `updated_at` TEXT, `collected_episode_count` INTEGER, `collected_season_count` INTEGER, `remote_confirmed` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`backend_id`, `item_media_type`))");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_collected_items_collected_at` ON `collected_items` (`collected_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_collected_items_item_media_type` ON `collected_items` (`item_media_type`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `watch_providers` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `provider_id` INTEGER NOT NULL, `provider_name` TEXT NOT NULL, `logo_path` TEXT, `provider_type` TEXT NOT NULL, `display_priority` INTEGER NOT NULL, `country_code` TEXT NOT NULL, `updated_at` INTEGER NOT NULL)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_providers_tmdb_id_media_type` ON `watch_providers` (`tmdb_id`, `media_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_providers_provider_id_country_code` ON `watch_providers` (`provider_id`, `country_code`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `favourite_items` (`backend_id` TEXT NOT NULL, `item_media_type` TEXT NOT NULL, `listed_at` TEXT NOT NULL, `notes` TEXT, `rank` INTEGER NOT NULL, `list_item_id` INTEGER, `remote_confirmed` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`backend_id`, `item_media_type`))");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_favourite_items_listed_at` ON `favourite_items` (`listed_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_favourite_items_item_media_type` ON `favourite_items` (`item_media_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_favourite_items_rank` ON `favourite_items` (`rank`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `credits` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `person_id` INTEGER NOT NULL, `person_name` TEXT NOT NULL, `credit_type` TEXT NOT NULL, `character` TEXT, `job` TEXT, `department` TEXT, `profile_path` TEXT, `display_order` INTEGER NOT NULL, `popularity` REAL, `gender` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_credits_tmdb_id_media_type` ON `credits` (`tmdb_id`, `media_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_credits_person_id` ON `credits` (`person_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_credits_credit_type_tmdb_id_media_type` ON `credits` (`credit_type`, `tmdb_id`, `media_type`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `production_companies` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `company_id` INTEGER NOT NULL, `company_name` TEXT NOT NULL, `logo_path` TEXT, `origin_country` TEXT, `updated_at` INTEGER NOT NULL)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_production_companies_tmdb_id_media_type` ON `production_companies` (`tmdb_id`, `media_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_production_companies_company_id` ON `production_companies` (`company_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `genres` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `genre_id` INTEGER NOT NULL, `genre_name` TEXT NOT NULL, `updated_at` INTEGER NOT NULL)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_genres_tmdb_id_media_type` ON `genres` (`tmdb_id`, `media_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_genres_genre_id` ON `genres` (`genre_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `watch_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `backend_history_id` TEXT NOT NULL, `watched_at` TEXT NOT NULL, `media_action` TEXT NOT NULL, `media_type` TEXT NOT NULL, `media_backend_id` TEXT NOT NULL, `media_tmdb_id` INTEGER, `media_title` TEXT, `media_year` INTEGER, `show_backend_id` TEXT, `show_title` TEXT, `season_number` INTEGER, `episode_number` INTEGER, `runtime` INTEGER, `still_url` TEXT, `show_tmdb_id` INTEGER, `watched_hour` INTEGER, `watched_day_of_week` INTEGER, `created_at` INTEGER NOT NULL DEFAULT 0, `provenance` TEXT NOT NULL DEFAULT 'UNKNOWN', `kind` TEXT NOT NULL DEFAULT 'PLAY', `seed_attempts` INTEGER NOT NULL DEFAULT 0, `last_seed_at` INTEGER NOT NULL DEFAULT 0, `pushed_at` INTEGER NOT NULL DEFAULT 0)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_watch_history_backend_history_id` ON `watch_history` (`backend_history_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_history_watched_at` ON `watch_history` (`watched_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_history_media_type_watched_at` ON `watch_history` (`media_type`, `watched_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_history_media_backend_id_media_type` ON `watch_history` (`media_backend_id`, `media_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_history_show_backend_id` ON `watch_history` (`show_backend_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_history_show_backend_id_season_number_episode_number` ON `watch_history` (`show_backend_id`, `season_number`, `episode_number`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_history_watched_hour` ON `watch_history` (`watched_hour`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_watch_history_watched_day_of_week` ON `watch_history` (`watched_day_of_week`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `custom_media_images` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `media_type` TEXT NOT NULL, `tmdb_id` INTEGER NOT NULL, `entity_backend_id` TEXT NOT NULL DEFAULT '', `custom_poster_url` TEXT, `custom_backdrop_url` TEXT, `updated_at` INTEGER NOT NULL)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_custom_media_images_media_type_tmdb_id_entity_backend_id` ON `custom_media_images` (`media_type`, `tmdb_id`, `entity_backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `movie_release_dates` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `iso_3166_1` TEXT NOT NULL, `type` INTEGER, `release_date` TEXT NOT NULL)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_movie_release_dates_tmdb_id_media_type_iso_3166_1` ON `movie_release_dates` (`tmdb_id`, `media_type`, `iso_3166_1`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `smart_lists` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `local_id` TEXT NOT NULL, `backend_id` TEXT, `rank` INTEGER NOT NULL, `name` TEXT NOT NULL, `source` TEXT NOT NULL, `media_type` TEXT NOT NULL, `filters` TEXT NOT NULL, `privacy` TEXT NOT NULL, `updated_at` TEXT NOT NULL)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_smart_lists_local_id` ON `smart_lists` (`local_id`)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_smart_lists_backend_id` ON `smart_lists` (`backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `saved_filters` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `local_id` TEXT NOT NULL, `backend_id` TEXT, `rank` INTEGER NOT NULL, `name` TEXT NOT NULL, `section` TEXT NOT NULL, `path` TEXT NOT NULL, `query` TEXT NOT NULL, `updated_at` TEXT NOT NULL)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_saved_filters_local_id` ON `saved_filters` (`local_id`)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_saved_filters_backend_id` ON `saved_filters` (`backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `user_comments` (`comment_id` INTEGER NOT NULL, `parent_id` INTEGER NOT NULL, `comment_text` TEXT NOT NULL, `spoiler` INTEGER NOT NULL, `review` INTEGER NOT NULL, `user_rating` INTEGER, `likes` INTEGER NOT NULL, `reply_count` INTEGER NOT NULL, `language` TEXT, `created_at` TEXT NOT NULL, `updated_at` TEXT NOT NULL, `item_type` TEXT NOT NULL, `item_trakt_id` INTEGER NOT NULL, `item_title` TEXT, `item_year` INTEGER, `tmdb_id` INTEGER, `show_trakt_id` INTEGER, `show_title` TEXT, `season_number` INTEGER, `episode_number` INTEGER, `episode_title` TEXT, `list_slug` TEXT, `list_owner_slug` TEXT, `poster_url` TEXT, `gif_url` TEXT, `gif_width` INTEGER, `gif_height` INTEGER, PRIMARY KEY(`comment_id`))");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_user_comments_item_type` ON `user_comments` (`item_type`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_user_comments_created_at` ON `user_comments` (`created_at`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `provider_catalog` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `country_code` TEXT NOT NULL, `media_type` TEXT NOT NULL, `provider_id` INTEGER NOT NULL, `provider_name` TEXT NOT NULL, `logo_path` TEXT, `display_priority` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_provider_catalog_country_code_media_type_provider_id` ON `provider_catalog` (`country_code`, `media_type`, `provider_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `availability_notifications` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `monetization` TEXT NOT NULL, `provider_id` INTEGER NOT NULL, `country_code` TEXT NOT NULL, `shown_at` TEXT NOT NULL)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_availability_notifications_tmdb_id_media_type_monetization_provider_id_country_code` ON `availability_notifications` (`tmdb_id`, `media_type`, `monetization`, `provider_id`, `country_code`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `people` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `backend_id` TEXT, `tmdb_id` INTEGER, `imdb_id` TEXT, `slug` TEXT, `name` TEXT NOT NULL, `headshot_url` TEXT, `known_for` TEXT, `birthday` TEXT)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_people_backend_id` ON `people` (`backend_id`)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_people_tmdb_id` ON `people` (`tmdb_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `person_shows` (`person_tmdb_id` INTEGER NOT NULL, `show_tmdb_id` INTEGER NOT NULL, `episode_count` INTEGER NOT NULL, `last_notified_season` INTEGER, PRIMARY KEY(`person_tmdb_id`, `show_tmdb_id`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `seed_ledger` (`rejected` INTEGER NOT NULL, `ledger_key` TEXT NOT NULL, `recorded_at` INTEGER NOT NULL, PRIMARY KEY(`rejected`, `ledger_key`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `unsynced_item` (`item_key` TEXT NOT NULL, `kind` TEXT NOT NULL, `reason` TEXT NOT NULL, `source` TEXT NOT NULL, `is_movie` INTEGER NOT NULL, `tmdb_id` INTEGER NOT NULL, `title` TEXT NOT NULL, `year` INTEGER, `poster_url` TEXT, `intent_json` TEXT NOT NULL, `override_backend_id` TEXT, `override_is_anime` INTEGER NOT NULL, `attempts` INTEGER NOT NULL, `first_failed_at` INTEGER NOT NULL, `last_failed_at` INTEGER NOT NULL, `override_season` INTEGER, `override_episode` INTEGER, `held_because` TEXT, PRIMARY KEY(`item_key`))");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_unsynced_item_tmdb_id_is_movie` ON `unsynced_item` (`tmdb_id`, `is_movie`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_unsynced_item_last_failed_at` ON `unsynced_item` (`last_failed_at`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `title_countries` (`tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `country` TEXT NOT NULL, PRIMARY KEY(`tmdb_id`, `media_type`, `country`))");
        qt.u(bjdVar, "CREATE VIEW `show_genre_concat` AS SELECT tmdb_id, GROUP_CONCAT(genre_name) AS genre_names FROM genres WHERE media_type = 'show' GROUP BY tmdb_id");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        qt.u(bjdVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '32dacd0a6cf1917838086e6b3dea67e7')");
    }

    public void b(bjd bjdVar) {
        qt.u(bjdVar, "DROP TABLE IF EXISTS `shows`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `movies`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `seasons`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `episodes`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `user_profile`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `user_stats`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `last_activity`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `sync_queue`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `sync_metadata`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `user_settings`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `comment_reactions`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `media_cache`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `local_lists`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `local_list_items`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `shown_notifications`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `hidden_items`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `notes`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `liked_lists`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `followed_lists`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `social_relationships`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `friend_activity_items`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `collected_items`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `watch_providers`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `favourite_items`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `credits`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `production_companies`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `genres`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `watch_history`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `custom_media_images`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `movie_release_dates`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `smart_lists`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `saved_filters`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `user_comments`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `provider_catalog`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `availability_notifications`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `people`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `person_shows`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `seed_ledger`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `unsynced_item`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `title_countries`");
        qt.u(bjdVar, "DROP VIEW IF EXISTS `show_genre_concat`");
    }

    public abstract Object c(bjd bjdVar, la3 la3Var);

    public Object d(bjd bjdVar, ce1 ce1Var) {
        Object objD0 = leg.d0(bjdVar, ce1Var);
        return objD0 == jc3.q ? objD0 : woi.a;
    }

    public abstract Object e(bjd bjdVar, la3 la3Var);
}
