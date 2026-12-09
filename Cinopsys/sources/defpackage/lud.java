package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lud extends s06 {
    public final /* synthetic */ byte i;

    public /* synthetic */ lud(byte b) {
        this.i = b;
    }

    private final void A0(jjd jjdVar, Object obj) {
        x1j x1jVar = (x1j) obj;
        jjdVar.getClass();
        x1jVar.getClass();
        jjdVar.e(1, x1jVar.a);
        jjdVar.A(2, x1jVar.b);
        jjdVar.A(3, x1jVar.c);
        jjdVar.A(4, x1jVar.d);
        jjdVar.A(5, x1jVar.e);
        jjdVar.A(6, x1jVar.f);
        Integer num = x1jVar.g;
        if (num == null) {
            jjdVar.j(7);
        } else {
            jjdVar.e(7, num.intValue());
        }
        String str = x1jVar.h;
        if (str == null) {
            jjdVar.j(8);
        } else {
            jjdVar.A(8, str);
        }
        Integer num2 = x1jVar.i;
        if (num2 == null) {
            jjdVar.j(9);
        } else {
            jjdVar.e(9, num2.intValue());
        }
        String str2 = x1jVar.j;
        if (str2 == null) {
            jjdVar.j(10);
        } else {
            jjdVar.A(10, str2);
        }
        String str3 = x1jVar.k;
        if (str3 == null) {
            jjdVar.j(11);
        } else {
            jjdVar.A(11, str3);
        }
        Integer num3 = x1jVar.l;
        if (num3 == null) {
            jjdVar.j(12);
        } else {
            jjdVar.e(12, num3.intValue());
        }
        Integer num4 = x1jVar.m;
        if (num4 == null) {
            jjdVar.j(13);
        } else {
            jjdVar.e(13, num4.intValue());
        }
        Integer num5 = x1jVar.n;
        if (num5 == null) {
            jjdVar.j(14);
        } else {
            jjdVar.e(14, num5.intValue());
        }
        String str4 = x1jVar.o;
        if (str4 == null) {
            jjdVar.j(15);
        } else {
            jjdVar.A(15, str4);
        }
        Integer num6 = x1jVar.p;
        if (num6 == null) {
            jjdVar.j(16);
        } else {
            jjdVar.e(16, num6.intValue());
        }
        Integer num7 = x1jVar.q;
        if (num7 == null) {
            jjdVar.j(17);
        } else {
            jjdVar.e(17, num7.intValue());
        }
        Integer num8 = x1jVar.r;
        if (num8 == null) {
            jjdVar.j(18);
        } else {
            jjdVar.e(18, num8.intValue());
        }
        jjdVar.e(19, x1jVar.s);
        se6 se6Var = x1jVar.t;
        se6Var.getClass();
        jjdVar.A(20, se6Var.name());
        re6 re6Var = x1jVar.u;
        re6Var.getClass();
        jjdVar.A(21, re6Var.name());
        jjdVar.e(22, x1jVar.v);
        jjdVar.e(23, x1jVar.w);
        jjdVar.e(24, x1jVar.x);
    }

    @Override // defpackage.s06
    public final String D() {
        switch (this.i) {
            case 0:
                return "INSERT OR IGNORE INTO `seasons` (`id`,`show_backend_id`,`season_number`,`backend_id`,`tmdb_id`,`aired_episodes`,`completed_episodes`,`is_in_watchlist`,`watchlisted_at`,`last_watched_at`,`user_rating`,`user_rating_precise`,`rated_at`,`tvdb_id`,`rating_remote_confirmed`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `seed_ledger` (`rejected`,`ledger_key`,`recorded_at`) VALUES (?,?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `shows` (`id`,`backend_id`,`tmdb_id`,`imdb_id`,`tvdb_id`,`slug`,`title`,`english_title`,`year`,`first_aired`,`airs_timezone`,`airs_day`,`airs_time`,`is_in_watchlist`,`is_anime`,`user_rating`,`user_rating_precise`,`aired_episodes`,`completed_episodes`,`specials_completed`,`last_watched_at`,`watchlisted_at`,`rated_at`,`backend_last_updated_at`,`updated_at`,`metadata_refreshed_at`,`runtime`,`rating`,`plays`,`status`,`anime_type`,`external_ids_json`,`watchlist_remote_confirmed`,`rating_remote_confirmed`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `shows` (`id`,`backend_id`,`tmdb_id`,`imdb_id`,`tvdb_id`,`slug`,`title`,`english_title`,`year`,`first_aired`,`airs_timezone`,`airs_day`,`airs_time`,`is_in_watchlist`,`is_anime`,`user_rating`,`user_rating_precise`,`aired_episodes`,`completed_episodes`,`specials_completed`,`last_watched_at`,`watchlisted_at`,`rated_at`,`backend_last_updated_at`,`updated_at`,`metadata_refreshed_at`,`runtime`,`rating`,`plays`,`status`,`anime_type`,`external_ids_json`,`watchlist_remote_confirmed`,`rating_remote_confirmed`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 4:
                return "INSERT OR IGNORE INTO `shown_notifications` (`id`,`media_type`,`backend_id`,`season_number`,`episode_number`,`shown_at`) VALUES (nullif(?, 0),?,?,?,?,?)";
            case 5:
                return "INSERT OR REPLACE INTO `smart_lists` (`id`,`local_id`,`backend_id`,`rank`,`name`,`source`,`media_type`,`filters`,`privacy`,`updated_at`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
            case 6:
                return "INSERT OR REPLACE INTO `social_relationships` (`relationship_type`,`user_slug`,`username`,`display_name`,`avatar_url`,`is_vip`,`relationship_at`,`cached_at`) VALUES (?,?,?,?,?,?,?,?)";
            case 7:
                return "INSERT OR REPLACE INTO `sync_metadata` (`category`,`last_pulled_remote_activity_at`,`last_sync_attempt_at`) VALUES (?,?,?)";
            case 8:
                return "INSERT OR REPLACE INTO `sync_queue` (`id`,`operation_type`,`media_type`,`backend_id`,`season_number`,`episode_number`,`payload`,`rated_at`,`listed_at`,`watched_at`,`created_at`,`retry_count`,`last_error`,`hidden_section`,`note_text`,`backend_note_id`,`owner_slug`,`is_rewatch`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 9:
                return "INSERT OR REPLACE INTO `unsynced_item` (`item_key`,`kind`,`reason`,`source`,`is_movie`,`tmdb_id`,`title`,`year`,`poster_url`,`intent_json`,`override_backend_id`,`override_is_anime`,`attempts`,`first_failed_at`,`last_failed_at`,`override_season`,`override_episode`,`held_because`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 10:
                return "INSERT OR REPLACE INTO `user_comments` (`comment_id`,`parent_id`,`comment_text`,`spoiler`,`review`,`user_rating`,`likes`,`reply_count`,`language`,`created_at`,`updated_at`,`item_type`,`item_trakt_id`,`item_title`,`item_year`,`tmdb_id`,`show_trakt_id`,`show_title`,`season_number`,`episode_number`,`episode_title`,`list_slug`,`list_owner_slug`,`poster_url`,`gif_url`,`gif_width`,`gif_height`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 11:
                return "INSERT OR IGNORE INTO `user_comments` (`comment_id`,`parent_id`,`comment_text`,`spoiler`,`review`,`user_rating`,`likes`,`reply_count`,`language`,`created_at`,`updated_at`,`item_type`,`item_trakt_id`,`item_title`,`item_year`,`tmdb_id`,`show_trakt_id`,`show_title`,`season_number`,`episode_number`,`episode_title`,`list_slug`,`list_owner_slug`,`poster_url`,`gif_url`,`gif_width`,`gif_height`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 12:
                return "INSERT OR REPLACE INTO `user_profile` (`id`,`user_name`,`name`,`slug`,`is_private`,`is_vip`,`avatar`,`cover_image`,`location`,`about`,`gender`,`age`,`timezone`,`date_format`,`time_24hr`,`joined_at`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return "INSERT OR REPLACE INTO `user_settings` (`id`,`list_count_limit`,`list_item_count_limit`,`watchlist_item_count_limit`,`favorites_item_count_limit`,`collection_item_count_limit`,`can_comment`,`can_like`,`can_follow`,`sharing_text_watching`,`fetched_at`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            case 14:
                return "INSERT OR IGNORE INTO `watch_history` (`id`,`backend_history_id`,`watched_at`,`media_action`,`media_type`,`media_backend_id`,`media_tmdb_id`,`media_title`,`media_year`,`show_backend_id`,`show_title`,`season_number`,`episode_number`,`runtime`,`still_url`,`show_tmdb_id`,`watched_hour`,`watched_day_of_week`,`created_at`,`provenance`,`kind`,`seed_attempts`,`last_seed_at`,`pushed_at`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `watch_providers` (`id`,`tmdb_id`,`media_type`,`provider_id`,`provider_name`,`logo_path`,`provider_type`,`display_priority`,`country_code`,`updated_at`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
        }
    }

    @Override // defpackage.s06
    public final void h(jjd jjdVar, Object obj) {
        switch (this.i) {
            case 0:
                xzd xzdVar = (xzd) obj;
                jjdVar.getClass();
                xzdVar.getClass();
                jjdVar.e(1, xzdVar.d());
                jjdVar.A(2, xzdVar.i());
                jjdVar.e(3, xzdVar.h());
                String strB = xzdVar.b();
                if (strB == null) {
                    jjdVar.j(4);
                } else {
                    jjdVar.A(4, strB);
                }
                Integer numJ = xzdVar.j();
                if (numJ == null) {
                    jjdVar.j(5);
                } else {
                    jjdVar.e(5, numJ.intValue());
                }
                Integer numA = xzdVar.a();
                if (numA == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.e(6, numA.intValue());
                }
                Integer numC = xzdVar.c();
                if (numC == null) {
                    jjdVar.j(7);
                } else {
                    jjdVar.e(7, numC.intValue());
                }
                jjdVar.e(8, xzdVar.o() ? 1L : 0L);
                String strN = xzdVar.n();
                if (strN == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.A(9, strN);
                }
                String strE = xzdVar.e();
                if (strE == null) {
                    jjdVar.j(10);
                } else {
                    jjdVar.A(10, strE);
                }
                Integer numL = xzdVar.l();
                if (numL == null) {
                    jjdVar.j(11);
                } else {
                    jjdVar.e(11, numL.intValue());
                }
                Double dM = xzdVar.m();
                if (dM == null) {
                    jjdVar.j(12);
                } else {
                    jjdVar.h(dM.doubleValue(), 12);
                }
                String strF = xzdVar.f();
                if (strF == null) {
                    jjdVar.j(13);
                } else {
                    jjdVar.A(13, strF);
                }
                String strK = xzdVar.k();
                if (strK == null) {
                    jjdVar.j(14);
                } else {
                    jjdVar.A(14, strK);
                }
                jjdVar.e(15, xzdVar.g() ? 1L : 0L);
                break;
            case 1:
                m4e m4eVar = (m4e) obj;
                jjdVar.getClass();
                m4eVar.getClass();
                jjdVar.e(1, m4eVar.c() ? 1L : 0L);
                jjdVar.A(2, m4eVar.a());
                jjdVar.e(3, m4eVar.b());
                break;
            case 2:
                cze czeVar = (cze) obj;
                jjdVar.getClass();
                czeVar.getClass();
                jjdVar.e(1, czeVar.m());
                jjdVar.A(2, czeVar.g());
                Integer numZ = czeVar.z();
                if (numZ == null) {
                    jjdVar.j(3);
                } else {
                    jjdVar.e(3, numZ.intValue());
                }
                String strN2 = czeVar.n();
                if (strN2 == null) {
                    jjdVar.j(4);
                } else {
                    jjdVar.A(4, strN2);
                }
                Integer numA2 = czeVar.A();
                if (numA2 == null) {
                    jjdVar.j(5);
                } else {
                    jjdVar.e(5, numA2.intValue());
                }
                String strV = czeVar.v();
                if (strV == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.A(6, strV);
                }
                jjdVar.A(7, czeVar.y());
                String strJ = czeVar.j();
                if (strJ == null) {
                    jjdVar.j(8);
                } else {
                    jjdVar.A(8, strJ);
                }
                Integer numG = czeVar.G();
                if (numG == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.e(9, numG.intValue());
                }
                String strL = czeVar.l();
                if (strL == null) {
                    jjdVar.j(10);
                } else {
                    jjdVar.A(10, strL);
                }
                String strE2 = czeVar.e();
                if (strE2 == null) {
                    jjdVar.j(11);
                } else {
                    jjdVar.A(11, strE2);
                }
                String strC = czeVar.c();
                if (strC == null) {
                    jjdVar.j(12);
                } else {
                    jjdVar.A(12, strC);
                }
                String strD = czeVar.d();
                if (strD == null) {
                    jjdVar.j(13);
                } else {
                    jjdVar.A(13, strD);
                }
                jjdVar.e(14, czeVar.I() ? 1L : 0L);
                jjdVar.e(15, czeVar.H() ? 1L : 0L);
                Integer numC2 = czeVar.C();
                if (numC2 == null) {
                    jjdVar.j(16);
                } else {
                    jjdVar.e(16, numC2.intValue());
                }
                Double D = czeVar.D();
                if (D == null) {
                    jjdVar.j(17);
                } else {
                    jjdVar.h(D.doubleValue(), 17);
                }
                Integer numB = czeVar.b();
                if (numB == null) {
                    jjdVar.j(18);
                } else {
                    jjdVar.e(18, numB.intValue());
                }
                Integer numI = czeVar.i();
                if (numI == null) {
                    jjdVar.j(19);
                } else {
                    jjdVar.e(19, numI.intValue());
                }
                jjdVar.e(20, czeVar.w());
                String strO = czeVar.o();
                if (strO == null) {
                    jjdVar.j(21);
                } else {
                    jjdVar.A(21, strO);
                }
                String strF2 = czeVar.F();
                if (strF2 == null) {
                    jjdVar.j(22);
                } else {
                    jjdVar.A(22, strF2);
                }
                String strR = czeVar.r();
                if (strR == null) {
                    jjdVar.j(23);
                } else {
                    jjdVar.A(23, strR);
                }
                String strH = czeVar.h();
                if (strH == null) {
                    jjdVar.j(24);
                } else {
                    jjdVar.A(24, strH);
                }
                jjdVar.e(25, czeVar.B());
                Long lP = czeVar.p();
                if (lP == null) {
                    jjdVar.j(26);
                } else {
                    jjdVar.e(26, lP.longValue());
                }
                Integer numU = czeVar.u();
                if (numU == null) {
                    jjdVar.j(27);
                } else {
                    jjdVar.e(27, numU.intValue());
                }
                Double dS = czeVar.s();
                if (dS == null) {
                    jjdVar.j(28);
                } else {
                    jjdVar.h(dS.doubleValue(), 28);
                }
                jjdVar.e(29, czeVar.q());
                String strX = czeVar.x();
                if (strX == null) {
                    jjdVar.j(30);
                } else {
                    jjdVar.A(30, strX);
                }
                String strF3 = czeVar.f();
                if (strF3 == null) {
                    jjdVar.j(31);
                } else {
                    jjdVar.A(31, strF3);
                }
                String strK2 = czeVar.k();
                if (strK2 == null) {
                    jjdVar.j(32);
                } else {
                    jjdVar.A(32, strK2);
                }
                jjdVar.e(33, czeVar.E() ? 1L : 0L);
                jjdVar.e(34, czeVar.t() ? 1L : 0L);
                break;
            case 3:
                cze czeVar2 = (cze) obj;
                jjdVar.getClass();
                czeVar2.getClass();
                jjdVar.e(1, czeVar2.m());
                jjdVar.A(2, czeVar2.g());
                Integer numZ2 = czeVar2.z();
                if (numZ2 == null) {
                    jjdVar.j(3);
                } else {
                    jjdVar.e(3, numZ2.intValue());
                }
                String strN3 = czeVar2.n();
                if (strN3 == null) {
                    jjdVar.j(4);
                } else {
                    jjdVar.A(4, strN3);
                }
                Integer numA3 = czeVar2.A();
                if (numA3 == null) {
                    jjdVar.j(5);
                } else {
                    jjdVar.e(5, numA3.intValue());
                }
                String strV2 = czeVar2.v();
                if (strV2 == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.A(6, strV2);
                }
                jjdVar.A(7, czeVar2.y());
                String strJ2 = czeVar2.j();
                if (strJ2 == null) {
                    jjdVar.j(8);
                } else {
                    jjdVar.A(8, strJ2);
                }
                Integer numG2 = czeVar2.G();
                if (numG2 == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.e(9, numG2.intValue());
                }
                String strL2 = czeVar2.l();
                if (strL2 == null) {
                    jjdVar.j(10);
                } else {
                    jjdVar.A(10, strL2);
                }
                String strE3 = czeVar2.e();
                if (strE3 == null) {
                    jjdVar.j(11);
                } else {
                    jjdVar.A(11, strE3);
                }
                String strC2 = czeVar2.c();
                if (strC2 == null) {
                    jjdVar.j(12);
                } else {
                    jjdVar.A(12, strC2);
                }
                String strD2 = czeVar2.d();
                if (strD2 == null) {
                    jjdVar.j(13);
                } else {
                    jjdVar.A(13, strD2);
                }
                jjdVar.e(14, czeVar2.I() ? 1L : 0L);
                jjdVar.e(15, czeVar2.H() ? 1L : 0L);
                Integer numC3 = czeVar2.C();
                if (numC3 == null) {
                    jjdVar.j(16);
                } else {
                    jjdVar.e(16, numC3.intValue());
                }
                Double D2 = czeVar2.D();
                if (D2 == null) {
                    jjdVar.j(17);
                } else {
                    jjdVar.h(D2.doubleValue(), 17);
                }
                Integer numB2 = czeVar2.b();
                if (numB2 == null) {
                    jjdVar.j(18);
                } else {
                    jjdVar.e(18, numB2.intValue());
                }
                Integer numI2 = czeVar2.i();
                if (numI2 == null) {
                    jjdVar.j(19);
                } else {
                    jjdVar.e(19, numI2.intValue());
                }
                jjdVar.e(20, czeVar2.w());
                String strO2 = czeVar2.o();
                if (strO2 == null) {
                    jjdVar.j(21);
                } else {
                    jjdVar.A(21, strO2);
                }
                String strF4 = czeVar2.F();
                if (strF4 == null) {
                    jjdVar.j(22);
                } else {
                    jjdVar.A(22, strF4);
                }
                String strR2 = czeVar2.r();
                if (strR2 == null) {
                    jjdVar.j(23);
                } else {
                    jjdVar.A(23, strR2);
                }
                String strH2 = czeVar2.h();
                if (strH2 == null) {
                    jjdVar.j(24);
                } else {
                    jjdVar.A(24, strH2);
                }
                jjdVar.e(25, czeVar2.B());
                Long lP2 = czeVar2.p();
                if (lP2 == null) {
                    jjdVar.j(26);
                } else {
                    jjdVar.e(26, lP2.longValue());
                }
                Integer numU2 = czeVar2.u();
                if (numU2 == null) {
                    jjdVar.j(27);
                } else {
                    jjdVar.e(27, numU2.intValue());
                }
                Double dS2 = czeVar2.s();
                if (dS2 == null) {
                    jjdVar.j(28);
                } else {
                    jjdVar.h(dS2.doubleValue(), 28);
                }
                jjdVar.e(29, czeVar2.q());
                String strX2 = czeVar2.x();
                if (strX2 == null) {
                    jjdVar.j(30);
                } else {
                    jjdVar.A(30, strX2);
                }
                String strF5 = czeVar2.f();
                if (strF5 == null) {
                    jjdVar.j(31);
                } else {
                    jjdVar.A(31, strF5);
                }
                String strK3 = czeVar2.k();
                if (strK3 == null) {
                    jjdVar.j(32);
                } else {
                    jjdVar.A(32, strK3);
                }
                jjdVar.e(33, czeVar2.E() ? 1L : 0L);
                jjdVar.e(34, czeVar2.t() ? 1L : 0L);
                break;
            case 4:
                s1f s1fVar = (s1f) obj;
                jjdVar.getClass();
                s1fVar.getClass();
                jjdVar.e(1, 0L);
                jjdVar.A(2, hi2.j(s1fVar.c()));
                jjdVar.A(3, s1fVar.a());
                Integer numD = s1fVar.d();
                if (numD == null) {
                    jjdVar.j(4);
                } else {
                    jjdVar.e(4, numD.intValue());
                }
                Integer numB3 = s1fVar.b();
                if (numB3 == null) {
                    jjdVar.j(5);
                } else {
                    jjdVar.e(5, numB3.intValue());
                }
                jjdVar.A(6, s1fVar.e());
                break;
            case 5:
                jwf jwfVar = (jwf) obj;
                jjdVar.getClass();
                jwfVar.getClass();
                jjdVar.e(1, jwfVar.c());
                jjdVar.A(2, jwfVar.d());
                String strA = jwfVar.a();
                if (strA == null) {
                    jjdVar.j(3);
                } else {
                    jjdVar.A(3, strA);
                }
                jjdVar.e(4, jwfVar.h());
                jjdVar.A(5, jwfVar.f());
                jjdVar.A(6, jwfVar.i());
                jjdVar.A(7, jwfVar.e());
                jjdVar.A(8, jwfVar.b());
                jjdVar.A(9, jwfVar.g());
                jjdVar.A(10, jwfVar.j());
                break;
            case 6:
                x0g x0gVar = (x0g) obj;
                jjdVar.getClass();
                x0gVar.getClass();
                jjdVar.A(1, w0g.a(x0gVar.e()));
                jjdVar.A(2, x0gVar.f());
                jjdVar.A(3, x0gVar.g());
                String strC3 = x0gVar.c();
                if (strC3 == null) {
                    jjdVar.j(4);
                } else {
                    jjdVar.A(4, strC3);
                }
                String strA2 = x0gVar.a();
                if (strA2 == null) {
                    jjdVar.j(5);
                } else {
                    jjdVar.A(5, strA2);
                }
                jjdVar.e(6, x0gVar.h() ? 1L : 0L);
                jjdVar.A(7, x0gVar.d());
                jjdVar.e(8, x0gVar.b());
                break;
            case 7:
                nmg nmgVar = (nmg) obj;
                jjdVar.getClass();
                nmgVar.getClass();
                skg skgVar = nmgVar.a;
                skgVar.getClass();
                jjdVar.A(1, skgVar.name());
                String str = nmgVar.b;
                if (str == null) {
                    jjdVar.j(2);
                } else {
                    jjdVar.A(2, str);
                }
                Long l = nmgVar.c;
                if (l != null) {
                    jjdVar.e(3, l.longValue());
                } else {
                    jjdVar.j(3);
                }
                break;
            case 8:
                vtg vtgVar = (vtg) obj;
                jjdVar.getClass();
                vtgVar.getClass();
                jjdVar.e(1, vtgVar.g());
                jjdVar.A(2, hi2.l(vtgVar.l()));
                jjdVar.A(3, hi2.j(vtgVar.j()));
                jjdVar.A(4, vtgVar.b());
                Integer numQ = vtgVar.q();
                if (numQ == null) {
                    jjdVar.j(5);
                } else {
                    jjdVar.e(5, numQ.intValue());
                }
                Integer numE = vtgVar.e();
                if (numE == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.e(6, numE.intValue());
                }
                String strN4 = vtgVar.n();
                if (strN4 == null) {
                    jjdVar.j(7);
                } else {
                    jjdVar.A(7, strN4);
                }
                String strO3 = vtgVar.o();
                if (strO3 == null) {
                    jjdVar.j(8);
                } else {
                    jjdVar.A(8, strO3);
                }
                String strI = vtgVar.i();
                if (strI == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.A(9, strI);
                }
                String strR3 = vtgVar.r();
                if (strR3 == null) {
                    jjdVar.j(10);
                } else {
                    jjdVar.A(10, strR3);
                }
                jjdVar.e(11, vtgVar.d());
                jjdVar.e(12, vtgVar.p());
                String strH3 = vtgVar.h();
                if (strH3 == null) {
                    jjdVar.j(13);
                } else {
                    jjdVar.A(13, strH3);
                }
                String strF6 = vtgVar.f();
                if (strF6 == null) {
                    jjdVar.j(14);
                } else {
                    jjdVar.A(14, strF6);
                }
                String strK4 = vtgVar.k();
                if (strK4 == null) {
                    jjdVar.j(15);
                } else {
                    jjdVar.A(15, strK4);
                }
                String strC4 = vtgVar.c();
                if (strC4 == null) {
                    jjdVar.j(16);
                } else {
                    jjdVar.A(16, strC4);
                }
                String strM = vtgVar.m();
                if (strM == null) {
                    jjdVar.j(17);
                } else {
                    jjdVar.A(17, strM);
                }
                jjdVar.e(18, vtgVar.s() ? 1L : 0L);
                break;
            case 9:
                oqi oqiVar = (oqi) obj;
                jjdVar.getClass();
                oqiVar.getClass();
                jjdVar.A(1, oqiVar.f());
                jjdVar.A(2, oqiVar.g());
                jjdVar.A(3, oqiVar.n());
                jjdVar.A(4, oqiVar.o());
                jjdVar.e(5, oqiVar.s() ? 1L : 0L);
                jjdVar.e(6, oqiVar.q());
                jjdVar.A(7, oqiVar.p());
                Integer numR = oqiVar.r();
                if (numR == null) {
                    jjdVar.j(8);
                } else {
                    jjdVar.e(8, numR.intValue());
                }
                String strM2 = oqiVar.m();
                if (strM2 == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.A(9, strM2);
                }
                jjdVar.A(10, oqiVar.e());
                String strI2 = oqiVar.i();
                if (strI2 == null) {
                    jjdVar.j(11);
                } else {
                    jjdVar.A(11, strI2);
                }
                jjdVar.e(12, oqiVar.k() ? 1L : 0L);
                jjdVar.e(13, oqiVar.b());
                jjdVar.e(14, oqiVar.c());
                jjdVar.e(15, oqiVar.h());
                Integer numL2 = oqiVar.l();
                if (numL2 == null) {
                    jjdVar.j(16);
                } else {
                    jjdVar.e(16, numL2.intValue());
                }
                Integer numJ2 = oqiVar.j();
                if (numJ2 == null) {
                    jjdVar.j(17);
                } else {
                    jjdVar.e(17, numJ2.intValue());
                }
                String strD3 = oqiVar.d();
                if (strD3 != null) {
                    jjdVar.A(18, strD3);
                } else {
                    jjdVar.j(18);
                }
                break;
            case 10:
                rti rtiVar = (rti) obj;
                jjdVar.getClass();
                rtiVar.getClass();
                jjdVar.e(1, rtiVar.b());
                jjdVar.e(2, rtiVar.r());
                jjdVar.A(3, rtiVar.c());
                jjdVar.e(4, rtiVar.y() ? 1L : 0L);
                jjdVar.e(5, rtiVar.u() ? 1L : 0L);
                Integer numB4 = rtiVar.B();
                if (numB4 == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.e(6, numB4.intValue());
                }
                jjdVar.e(7, rtiVar.o());
                jjdVar.e(8, rtiVar.t());
                String strN5 = rtiVar.n();
                if (strN5 == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.A(9, strN5);
                }
                jjdVar.A(10, rtiVar.d());
                jjdVar.A(11, rtiVar.A());
                jjdVar.A(12, rtiVar.l());
                jjdVar.e(13, rtiVar.k());
                String strJ3 = rtiVar.j();
                if (strJ3 == null) {
                    jjdVar.j(14);
                } else {
                    jjdVar.A(14, strJ3);
                }
                Integer numM = rtiVar.m();
                if (numM == null) {
                    jjdVar.j(15);
                } else {
                    jjdVar.e(15, numM.intValue());
                }
                Integer numZ3 = rtiVar.z();
                if (numZ3 == null) {
                    jjdVar.j(16);
                } else {
                    jjdVar.e(16, numZ3.intValue());
                }
                Long lX = rtiVar.x();
                if (lX == null) {
                    jjdVar.j(17);
                } else {
                    jjdVar.e(17, lX.longValue());
                }
                String strW = rtiVar.w();
                if (strW == null) {
                    jjdVar.j(18);
                } else {
                    jjdVar.A(18, strW);
                }
                Integer numV = rtiVar.v();
                if (numV == null) {
                    jjdVar.j(19);
                } else {
                    jjdVar.e(19, numV.intValue());
                }
                Integer numE2 = rtiVar.e();
                if (numE2 == null) {
                    jjdVar.j(20);
                } else {
                    jjdVar.e(20, numE2.intValue());
                }
                String strF7 = rtiVar.f();
                if (strF7 == null) {
                    jjdVar.j(21);
                } else {
                    jjdVar.A(21, strF7);
                }
                String strQ = rtiVar.q();
                if (strQ == null) {
                    jjdVar.j(22);
                } else {
                    jjdVar.A(22, strQ);
                }
                String strP = rtiVar.p();
                if (strP == null) {
                    jjdVar.j(23);
                } else {
                    jjdVar.A(23, strP);
                }
                String strS = rtiVar.s();
                if (strS == null) {
                    jjdVar.j(24);
                } else {
                    jjdVar.A(24, strS);
                }
                String strH4 = rtiVar.h();
                if (strH4 == null) {
                    jjdVar.j(25);
                } else {
                    jjdVar.A(25, strH4);
                }
                Integer numI3 = rtiVar.i();
                if (numI3 == null) {
                    jjdVar.j(26);
                } else {
                    jjdVar.e(26, numI3.intValue());
                }
                Integer numG3 = rtiVar.g();
                if (numG3 != null) {
                    jjdVar.e(27, numG3.intValue());
                } else {
                    jjdVar.j(27);
                }
                break;
            case 11:
                rti rtiVar2 = (rti) obj;
                jjdVar.getClass();
                rtiVar2.getClass();
                jjdVar.e(1, rtiVar2.b());
                jjdVar.e(2, rtiVar2.r());
                jjdVar.A(3, rtiVar2.c());
                jjdVar.e(4, rtiVar2.y() ? 1L : 0L);
                jjdVar.e(5, rtiVar2.u() ? 1L : 0L);
                Integer numB5 = rtiVar2.B();
                if (numB5 == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.e(6, numB5.intValue());
                }
                jjdVar.e(7, rtiVar2.o());
                jjdVar.e(8, rtiVar2.t());
                String strN6 = rtiVar2.n();
                if (strN6 == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.A(9, strN6);
                }
                jjdVar.A(10, rtiVar2.d());
                jjdVar.A(11, rtiVar2.A());
                jjdVar.A(12, rtiVar2.l());
                jjdVar.e(13, rtiVar2.k());
                String strJ4 = rtiVar2.j();
                if (strJ4 == null) {
                    jjdVar.j(14);
                } else {
                    jjdVar.A(14, strJ4);
                }
                Integer numM2 = rtiVar2.m();
                if (numM2 == null) {
                    jjdVar.j(15);
                } else {
                    jjdVar.e(15, numM2.intValue());
                }
                Integer numZ4 = rtiVar2.z();
                if (numZ4 == null) {
                    jjdVar.j(16);
                } else {
                    jjdVar.e(16, numZ4.intValue());
                }
                Long lX2 = rtiVar2.x();
                if (lX2 == null) {
                    jjdVar.j(17);
                } else {
                    jjdVar.e(17, lX2.longValue());
                }
                String strW2 = rtiVar2.w();
                if (strW2 == null) {
                    jjdVar.j(18);
                } else {
                    jjdVar.A(18, strW2);
                }
                Integer numV2 = rtiVar2.v();
                if (numV2 == null) {
                    jjdVar.j(19);
                } else {
                    jjdVar.e(19, numV2.intValue());
                }
                Integer numE3 = rtiVar2.e();
                if (numE3 == null) {
                    jjdVar.j(20);
                } else {
                    jjdVar.e(20, numE3.intValue());
                }
                String strF8 = rtiVar2.f();
                if (strF8 == null) {
                    jjdVar.j(21);
                } else {
                    jjdVar.A(21, strF8);
                }
                String strQ2 = rtiVar2.q();
                if (strQ2 == null) {
                    jjdVar.j(22);
                } else {
                    jjdVar.A(22, strQ2);
                }
                String strP2 = rtiVar2.p();
                if (strP2 == null) {
                    jjdVar.j(23);
                } else {
                    jjdVar.A(23, strP2);
                }
                String strS2 = rtiVar2.s();
                if (strS2 == null) {
                    jjdVar.j(24);
                } else {
                    jjdVar.A(24, strS2);
                }
                String strH5 = rtiVar2.h();
                if (strH5 == null) {
                    jjdVar.j(25);
                } else {
                    jjdVar.A(25, strH5);
                }
                Integer numI4 = rtiVar2.i();
                if (numI4 == null) {
                    jjdVar.j(26);
                } else {
                    jjdVar.e(26, numI4.intValue());
                }
                Integer numG4 = rtiVar2.g();
                if (numG4 != null) {
                    jjdVar.e(27, numG4.intValue());
                } else {
                    jjdVar.j(27);
                }
                break;
            case 12:
                rui ruiVar = (rui) obj;
                jjdVar.getClass();
                ruiVar.getClass();
                jjdVar.e(1, ruiVar.a);
                String str2 = ruiVar.b;
                if (str2 == null) {
                    jjdVar.j(2);
                } else {
                    jjdVar.A(2, str2);
                }
                String str3 = ruiVar.c;
                if (str3 == null) {
                    jjdVar.j(3);
                } else {
                    jjdVar.A(3, str3);
                }
                String str4 = ruiVar.d;
                if (str4 == null) {
                    jjdVar.j(4);
                } else {
                    jjdVar.A(4, str4);
                }
                jjdVar.e(5, ruiVar.e ? 1L : 0L);
                jjdVar.e(6, ruiVar.f ? 1L : 0L);
                String str5 = ruiVar.g;
                if (str5 == null) {
                    jjdVar.j(7);
                } else {
                    jjdVar.A(7, str5);
                }
                String str6 = ruiVar.h;
                if (str6 == null) {
                    jjdVar.j(8);
                } else {
                    jjdVar.A(8, str6);
                }
                String str7 = ruiVar.i;
                if (str7 == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.A(9, str7);
                }
                String str8 = ruiVar.j;
                if (str8 == null) {
                    jjdVar.j(10);
                } else {
                    jjdVar.A(10, str8);
                }
                String str9 = ruiVar.k;
                if (str9 == null) {
                    jjdVar.j(11);
                } else {
                    jjdVar.A(11, str9);
                }
                Integer num = ruiVar.l;
                if (num == null) {
                    jjdVar.j(12);
                } else {
                    jjdVar.e(12, num.intValue());
                }
                String str10 = ruiVar.m;
                if (str10 == null) {
                    jjdVar.j(13);
                } else {
                    jjdVar.A(13, str10);
                }
                String str11 = ruiVar.n;
                if (str11 == null) {
                    jjdVar.j(14);
                } else {
                    jjdVar.A(14, str11);
                }
                jjdVar.e(15, ruiVar.o ? 1L : 0L);
                String str12 = ruiVar.p;
                if (str12 != null) {
                    jjdVar.A(16, str12);
                } else {
                    jjdVar.j(16);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                tui tuiVar = (tui) obj;
                jjdVar.getClass();
                tuiVar.getClass();
                jjdVar.e(1, tuiVar.a);
                jjdVar.e(2, tuiVar.b);
                jjdVar.e(3, tuiVar.c);
                jjdVar.e(4, tuiVar.d);
                jjdVar.e(5, tuiVar.e);
                jjdVar.e(6, tuiVar.f);
                jjdVar.e(7, tuiVar.g ? 1L : 0L);
                jjdVar.e(8, tuiVar.h ? 1L : 0L);
                jjdVar.e(9, tuiVar.i ? 1L : 0L);
                String str13 = tuiVar.j;
                if (str13 == null) {
                    jjdVar.j(10);
                } else {
                    jjdVar.A(10, str13);
                }
                jjdVar.e(11, tuiVar.k);
                break;
            case 14:
                A0(jjdVar, obj);
                break;
            default:
                z2j z2jVar = (z2j) obj;
                jjdVar.getClass();
                z2jVar.getClass();
                jjdVar.e(1, 0L);
                jjdVar.e(2, z2jVar.h());
                jjdVar.A(3, z2jVar.d());
                jjdVar.e(4, z2jVar.e());
                jjdVar.A(5, z2jVar.f());
                String strC5 = z2jVar.c();
                if (strC5 == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.A(6, strC5);
                }
                jjdVar.A(7, z2jVar.g());
                jjdVar.e(8, z2jVar.b());
                jjdVar.A(9, z2jVar.a());
                jjdVar.e(10, z2jVar.i());
                break;
        }
    }

    public /* synthetic */ lud(Object obj, byte b) {
        this.i = b;
    }
}
