package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class wfe {
    public static final Set b = ze0.f1(new String[]{"action_button_quick_menu_order", "action_button_detail_screen_order", "action_button_quick_menu_disabled", "action_button_detail_screen_disabled"});
    public static final Set c = ze0.f1(new String[]{"accent_per_service", "festive_enabled", "ignore_leading_articles_in_title_sort", "show_background_gradients", "in_app_trailer_player", "haptics_enabled", "celebrate_achievements", "liquid_glass_enabled", "badge_show_watchlist", "badge_show_watching", "badge_show_watched", "badge_show_collected", "badge_show_favourite", "badge_show_note", "badge_show_rating", "badge_show_custom_list", "badge_show_provider_logos", "spoiler_hide_episode_titles", "spoiler_hide_episode_overviews", "spoiler_hide_episode_stills", "spoiler_hide_ratings", "spoiler_tap_to_reveal", "stremio_button_enabled", "nuvio_button_enabled", "plex_button_enabled", "quick_rate_enabled", "include_specials", "exclude_hidden_from_stats", "show_watchlist_in_watching", "seasons_ascending", "episodes_ascending", "show_upcoming_movie_notifications", "show_upcoming_episode_notifications", "notify_on_hold_episodes", "notify_availability_my_services", "notify_person_skip_tracked", "notify_person_skip_self", "notify_availability_digital", "discover_hide_watched_movies", "discover_hide_watched_shows", "discover_hide_watched_anime", "discover_hide_watching_shows", "discover_hide_watching_anime", "discover_hide_watchlist_movies", "discover_hide_watchlist_shows", "discover_hide_watchlist_anime", "discover_hide_collected_movies", "discover_hide_collected_shows", "discover_hide_collected_anime"});
    public static final ybe d;
    public final eo3 a;

    static {
        ybe ybeVar = new ybe();
        ybeVar.addAll(bn1.O("theme_mode", "accent_theme", "navigation_style"));
        ws4 ws4Var = wv0.z;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        while (g2VarE.hasNext()) {
            ybeVar.add("accent_theme_" + ((wv0) g2VarE.next()).name());
        }
        ybeVar.addAll(bn1.O("anime_title_language", "seasons_layout_style", "comment_language", "comments_source"));
        ybeVar.addAll(bn1.O("selected_country", "my_streaming_provider_ids", "notification_timing"));
        ybeVar.addAll(bn1.O("default_bottom_tab", "default_media_tab"));
        ybeVar.addAll(bn1.O("action_button_order", "action_button_disabled", "action_button_quick_menu_order", "action_button_detail_screen_order", "action_button_quick_menu_disabled", "action_button_detail_screen_disabled", "detail_section_order_movie", "detail_section_order_show", "detail_section_hidden_movie", "detail_section_hidden_show", "profile_section_order", "profile_section_disabled", "progress_movie_tab_order", "progress_show_tab_order", "progress_anime_tab_order", "progress_movie_tab_disabled", "progress_show_tab_disabled", "progress_anime_tab_disabled", "rating_source_order", "rating_source_disabled", "episode_ratings_source", "episode_ratings_view"));
        ArrayList arrayList = vc8.j;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wv0 wv0Var = (wv0) obj;
            ArrayList arrayList2 = vc8.j;
            ybeVar.add(ul8.T(wv0Var, "profile_backdrop_mode"));
            ybeVar.add(ul8.T(wv0Var, "profile_backdrop_url"));
            ybeVar.add(ul8.T(wv0Var, "profile_backdrop_rule"));
        }
        ws4 ws4Var2 = wv0.z;
        g2 g2VarE2 = tb2.e(ws4Var2, ws4Var2);
        while (g2VarE2.hasNext()) {
            String lowerCase = ((wv0) g2VarE2.next()).name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            ybeVar.add("content_types_".concat(lowerCase));
            ybeVar.add("content_types_order_".concat(lowerCase));
        }
        d = ual.f(ybeVar);
    }

    public wfe(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        ufe ufeVar;
        if (la3Var instanceof ufe) {
            ufeVar = (ufe) la3Var;
            int i = ufeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ufeVar.x = i - Integer.MIN_VALUE;
            } else {
                ufeVar = new ufe(this, la3Var);
            }
        } else {
            ufeVar = new ufe(this, la3Var);
        }
        Object objV = ufeVar.v;
        int i2 = ufeVar.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            ufeVar.x = 1;
            objV = bf3.v(rg5VarB, ufeVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        Map mapA = ((t3a) objV).a();
        zi8 zi8Var = new zi8();
        for (String str : c) {
            str.getClass();
            Object obj = mapA.get(new qpb(str));
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null) {
                f17 f17Var = xa7.a;
                zi8Var.put(str, new jb7(bool, false, null));
            }
        }
        Object it = d.iterator();
        while (((yi8) it).hasNext()) {
            String str2 = (String) ((wi8) it).next();
            Object obj2 = mapA.get(bv3.Q(str2));
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            if (str3 != null) {
                zi8Var.put(str2, xa7.b(str3));
            }
        }
        zi8 zi8VarB = zi8Var.b();
        if (zi8VarB.isEmpty()) {
            zi8VarB = null;
        }
        if (zi8VarB != null) {
            return new tfe(zi8VarB);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(tfe tfeVar, la3 la3Var) {
        vfe vfeVar;
        if (la3Var instanceof vfe) {
            vfeVar = (vfe) la3Var;
            int i = vfeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vfeVar.x = i - Integer.MIN_VALUE;
            } else {
                vfeVar = new vfe(this, la3Var);
            }
        } else {
            vfeVar = new vfe(this, la3Var);
        }
        Object obj = vfeVar.v;
        int i2 = vfeVar.x;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            if (tfeVar != null) {
                eo3 eo3Var = this.a;
                t6a t6aVar = new t6a(tfeVar, ja3Var, (byte) 15);
                vfeVar.x = 1;
                Object objE = jn4.E(eo3Var, t6aVar, vfeVar);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            }
            return woiVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
        }
    }
}
