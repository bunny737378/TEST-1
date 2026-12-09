package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kq9 extends s06 {
    public final /* synthetic */ byte i;

    public /* synthetic */ kq9(byte b) {
        this.i = b;
    }

    @Override // defpackage.s06
    public final String D() {
        switch (this.i) {
            case 0:
                return "INSERT OR REPLACE INTO `blocked_users` (`key`,`name`,`service`,`slug_key`,`blocked_at`) VALUES (?,?,?,?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `hidden_comments` (`ref`,`service`,`author_name`,`snippet`,`subject_title`,`hidden_at`) VALUES (?,?,?,?,?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `provider_catalog` (`id`,`country_code`,`media_type`,`provider_id`,`provider_name`,`logo_path`,`display_priority`,`updated_at`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `shows` (`id`,`backend_id`,`tmdb_id`,`imdb_id`,`tvdb_id`,`slug`,`title`,`english_title`,`year`,`first_aired`,`airs_timezone`,`airs_day`,`airs_time`,`is_in_watchlist`,`is_anime`,`user_rating`,`user_rating_precise`,`aired_episodes`,`completed_episodes`,`specials_completed`,`last_watched_at`,`watchlisted_at`,`rated_at`,`backend_last_updated_at`,`updated_at`,`metadata_refreshed_at`,`runtime`,`rating`,`plays`,`status`,`anime_type`,`external_ids_json`,`watchlist_remote_confirmed`,`rating_remote_confirmed`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `title_countries` (`tmdb_id`,`media_type`,`country`) VALUES (?,?,?)";
        }
    }

    @Override // defpackage.s06
    public final void h(jjd jjdVar, Object obj) {
        switch (this.i) {
            case 0:
                mj1 mj1Var = (mj1) obj;
                jjdVar.getClass();
                mj1Var.getClass();
                jjdVar.A(1, mj1Var.a);
                jjdVar.A(2, mj1Var.b);
                jjdVar.A(3, mj1Var.c);
                String str = mj1Var.d;
                if (str == null) {
                    jjdVar.j(4);
                } else {
                    jjdVar.A(4, str);
                }
                jjdVar.e(5, mj1Var.e);
                break;
            case 1:
                zb6 zb6Var = (zb6) obj;
                jjdVar.getClass();
                zb6Var.getClass();
                jjdVar.A(1, zb6Var.a);
                jjdVar.A(2, zb6Var.b);
                String str2 = zb6Var.c;
                if (str2 == null) {
                    jjdVar.j(3);
                } else {
                    jjdVar.A(3, str2);
                }
                jjdVar.A(4, zb6Var.d);
                String str3 = zb6Var.e;
                if (str3 == null) {
                    jjdVar.j(5);
                } else {
                    jjdVar.A(5, str3);
                }
                jjdVar.e(6, zb6Var.f);
                break;
            case 2:
                ngc ngcVar = (ngc) obj;
                jjdVar.getClass();
                ngcVar.getClass();
                jjdVar.e(1, ngcVar.a);
                jjdVar.A(2, ngcVar.b);
                jjdVar.A(3, ngcVar.c);
                jjdVar.e(4, ngcVar.d);
                jjdVar.A(5, ngcVar.e);
                String str4 = ngcVar.f;
                if (str4 == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.A(6, str4);
                }
                jjdVar.e(7, ngcVar.g);
                jjdVar.e(8, ngcVar.h);
                break;
            case 3:
                cze czeVar = (cze) obj;
                jjdVar.getClass();
                czeVar.getClass();
                jjdVar.e(1, czeVar.a);
                jjdVar.A(2, czeVar.b);
                Integer num = czeVar.c;
                if (num == null) {
                    jjdVar.j(3);
                } else {
                    jjdVar.e(3, num.intValue());
                }
                String str5 = czeVar.d;
                if (str5 == null) {
                    jjdVar.j(4);
                } else {
                    jjdVar.A(4, str5);
                }
                Integer num2 = czeVar.e;
                if (num2 == null) {
                    jjdVar.j(5);
                } else {
                    jjdVar.e(5, num2.intValue());
                }
                String str6 = czeVar.f;
                if (str6 == null) {
                    jjdVar.j(6);
                } else {
                    jjdVar.A(6, str6);
                }
                jjdVar.A(7, czeVar.g);
                String str7 = czeVar.h;
                if (str7 == null) {
                    jjdVar.j(8);
                } else {
                    jjdVar.A(8, str7);
                }
                Integer num3 = czeVar.i;
                if (num3 == null) {
                    jjdVar.j(9);
                } else {
                    jjdVar.e(9, num3.intValue());
                }
                String str8 = czeVar.j;
                if (str8 == null) {
                    jjdVar.j(10);
                } else {
                    jjdVar.A(10, str8);
                }
                String str9 = czeVar.k;
                if (str9 == null) {
                    jjdVar.j(11);
                } else {
                    jjdVar.A(11, str9);
                }
                String str10 = czeVar.l;
                if (str10 == null) {
                    jjdVar.j(12);
                } else {
                    jjdVar.A(12, str10);
                }
                String str11 = czeVar.m;
                if (str11 == null) {
                    jjdVar.j(13);
                } else {
                    jjdVar.A(13, str11);
                }
                jjdVar.e(14, czeVar.n ? 1L : 0L);
                jjdVar.e(15, czeVar.o ? 1L : 0L);
                Integer num4 = czeVar.p;
                if (num4 == null) {
                    jjdVar.j(16);
                } else {
                    jjdVar.e(16, num4.intValue());
                }
                Double d = czeVar.q;
                if (d == null) {
                    jjdVar.j(17);
                } else {
                    jjdVar.h(d.doubleValue(), 17);
                }
                Integer num5 = czeVar.r;
                if (num5 == null) {
                    jjdVar.j(18);
                } else {
                    jjdVar.e(18, num5.intValue());
                }
                Integer num6 = czeVar.s;
                if (num6 == null) {
                    jjdVar.j(19);
                } else {
                    jjdVar.e(19, num6.intValue());
                }
                jjdVar.e(20, czeVar.t);
                String str12 = czeVar.u;
                if (str12 == null) {
                    jjdVar.j(21);
                } else {
                    jjdVar.A(21, str12);
                }
                String str13 = czeVar.v;
                if (str13 == null) {
                    jjdVar.j(22);
                } else {
                    jjdVar.A(22, str13);
                }
                String str14 = czeVar.w;
                if (str14 == null) {
                    jjdVar.j(23);
                } else {
                    jjdVar.A(23, str14);
                }
                String str15 = czeVar.x;
                if (str15 == null) {
                    jjdVar.j(24);
                } else {
                    jjdVar.A(24, str15);
                }
                jjdVar.e(25, czeVar.y);
                Long l = czeVar.z;
                if (l == null) {
                    jjdVar.j(26);
                } else {
                    jjdVar.e(26, l.longValue());
                }
                Integer num7 = czeVar.A;
                if (num7 == null) {
                    jjdVar.j(27);
                } else {
                    jjdVar.e(27, num7.intValue());
                }
                Double d2 = czeVar.B;
                if (d2 == null) {
                    jjdVar.j(28);
                } else {
                    jjdVar.h(d2.doubleValue(), 28);
                }
                jjdVar.e(29, czeVar.C);
                String str16 = czeVar.D;
                if (str16 == null) {
                    jjdVar.j(30);
                } else {
                    jjdVar.A(30, str16);
                }
                String str17 = czeVar.E;
                if (str17 == null) {
                    jjdVar.j(31);
                } else {
                    jjdVar.A(31, str17);
                }
                String str18 = czeVar.F;
                if (str18 == null) {
                    jjdVar.j(32);
                } else {
                    jjdVar.A(32, str18);
                }
                jjdVar.e(33, czeVar.G ? 1L : 0L);
                jjdVar.e(34, czeVar.H ? 1L : 0L);
                break;
            default:
                gdh gdhVar = (gdh) obj;
                jjdVar.getClass();
                gdhVar.getClass();
                jjdVar.e(1, gdhVar.a);
                jjdVar.A(2, gdhVar.b);
                jjdVar.A(3, gdhVar.c);
                break;
        }
    }
}
