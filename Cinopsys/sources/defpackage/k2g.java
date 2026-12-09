package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k2g {
    public static final Object a = new Object();
    public static final ne b = new ne("android.widget.extra.CHECKED");
    public static final byte[] c = new byte[0];
    public static jw6 d = null;
    public static jw6 e = null;
    public static jw6 f = null;
    public static jw6 g = null;
    public static volatile boolean h = true;
    public static jw6 i;

    public static final String A(long j, String str, Locale locale, LinkedHashMap linkedHashMap) {
        String strP = lra.p("S:", str, locale.toLanguageTag());
        Object obj = linkedHashMap.get(strP);
        Object obj2 = obj;
        if (obj == null) {
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            instanceForSkeleton.setTimeZone(TimeZone.GMT_ZONE);
            linkedHashMap.put(strP, instanceForSkeleton);
            obj2 = instanceForSkeleton;
        }
        return ((DateFormat) obj2).format(new Date(j));
    }

    public static final float B(float f2, float f3, int i2) {
        float f4 = ((f2 / 6.0f) * i2) + f3;
        return f4 - ((float) Math.floor(f4));
    }

    public static /* synthetic */ float C(float f2, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        return B(f2, 0.0f, i2);
    }

    public static final jw6 D() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Animation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(15.0f, 2.0f);
        q6bVarI.e(-2.71f, 0.0f, -5.05f, 1.54f, -6.22f, 3.78f);
        q6bVarI.e(-1.28f, 0.67f, -2.34f, 1.72f, -3.0f, 3.0f);
        q6bVarI.d(3.54f, 9.95f, 2.0f, 12.29f, 2.0f, 15.0f);
        q6bVarI.e(0.0f, 3.87f, 3.13f, 7.0f, 7.0f, 7.0f);
        q6bVarI.e(2.71f, 0.0f, 5.05f, -1.54f, 6.22f, -3.78f);
        q6bVarI.e(1.28f, -0.67f, 2.34f, -1.72f, 3.0f, -3.0f);
        q6bVarI.d(20.46f, 14.05f, 22.0f, 11.71f, 22.0f, 9.0f);
        q6bVarI.d(22.0f, 5.13f, 18.87f, 2.0f, 15.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(9.0f, 20.0f);
        q6bVarI.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        q6bVarI.e(0.0f, -1.12f, 0.37f, -2.16f, 1.0f, -3.0f);
        q6bVarI.e(0.0f, 3.87f, 3.13f, 7.0f, 7.0f, 7.0f);
        q6bVarI.d(11.16f, 19.63f, 10.12f, 20.0f, 9.0f, 20.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 17.0f);
        q6bVarI.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        q6bVarI.e(0.0f, -1.12f, 0.37f, -2.16f, 1.0f, -3.0f);
        q6bVarI.e(0.0f, 3.86f, 3.13f, 6.99f, 7.0f, 7.0f);
        q6bVarI.d(14.16f, 16.63f, 13.12f, 17.0f, 12.0f, 17.0f);
        q6bVarI.c();
        q6bVarI.j(16.7f, 13.7f);
        q6bVarI.d(16.17f, 13.89f, 15.6f, 14.0f, 15.0f, 14.0f);
        q6bVarI.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        q6bVarI.e(0.0f, -0.6f, 0.11f, -1.17f, 0.3f, -1.7f);
        q6bVarI.d(10.83f, 7.11f, 11.4f, 7.0f, 12.0f, 7.0f);
        q6bVarI.e(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        q6bVarI.d(17.0f, 12.6f, 16.89f, 13.17f, 16.7f, 13.7f);
        q6bVarI.c();
        q6bVarI.j(19.0f, 12.0f);
        q6bVarI.e(0.0f, -3.86f, -3.13f, -6.99f, -7.0f, -7.0f);
        q6bVarI.e(0.84f, -0.63f, 1.87f, -1.0f, 3.0f, -1.0f);
        q6bVarI.e(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        q6bVarI.d(20.0f, 10.12f, 19.63f, 11.16f, 19.0f, 12.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 E() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.ArrowDownward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(20.0f, 12.0f, -1.41f, -1.41f);
        q6bVarJ.h(13.0f, 16.17f);
        q6bVarJ.n(4.0f);
        q6bVarJ.g(-2.0f);
        q6bVarJ.o(12.17f);
        q6bVarJ.i(-5.58f, -5.59f);
        q6bVarJ.h(4.0f, 12.0f);
        tb2.B(q6bVarJ, 8.0f, 8.0f, 8.0f, -8.0f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static final List F(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attributes_error_response");
            if (jSONObjectOptJSONObject != null) {
                jSONObject = jSONObjectOptJSONObject;
            }
            Integer num = null;
            if (jSONObjectOptJSONObject == null) {
                int iOptInt = jSONObject.optInt("code");
                Integer numValueOf = Integer.valueOf(iOptInt);
                if (iOptInt > 0) {
                    num = numValueOf;
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("attribute_errors");
            if (jSONArrayOptJSONArray != null) {
                int i2 = 0;
                u47 u47VarB0 = zsk.b0(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList(rl2.t0(u47VarB0, 10));
                Iterator it = u47VarB0.iterator();
                while (true) {
                    t47 t47Var = (t47) it;
                    if (!t47Var.u) {
                        break;
                    }
                    arrayList.add(jSONArrayOptJSONArray.getJSONObject(t47Var.nextInt()));
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    JSONObject jSONObject2 = (JSONObject) obj;
                    if (jSONObject2.has("key_name") && jSONObject2.has("message")) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    JSONObject jSONObject3 = (JSONObject) obj2;
                    String string = jSONObject3.getString("key_name");
                    string.getClass();
                    String string2 = jSONObject3.getString("message");
                    string2.getClass();
                    arrayList3.add(new ceg(num, string, string2));
                }
                return ql2.y1(arrayList3);
            }
        }
        return mp4.q;
    }

    public static final int G(gz1 gz1Var) {
        switch (gz1Var.ordinal()) {
            case 0:
                return R.string.share_card_what_episode;
            case 1:
                return R.string.share_card_what_episode_untitled;
            case 2:
                return R.string.share_card_watched;
            case 3:
                return R.string.share_card_finished;
            case 4:
                return R.string.share_card_caught_up;
            case 5:
                return R.string.share_card_full_review;
            case 6:
                return R.string.share_card_period_all_time;
            case 7:
                return R.string.share_card_period_year;
            case 8:
                return R.string.share_card_watch_time;
            case 9:
                return R.string.share_card_unit_hours;
            case 10:
                return R.string.share_card_unit_minutes;
            case 11:
                return R.string.share_card_tv_share;
            case 12:
                return R.string.share_card_longest_streak;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return R.string.share_card_rating_generous;
            case 14:
                return R.string.share_card_rating_balanced;
            case 15:
                return R.string.share_card_rating_tough;
            case 16:
                return R.string.share_card_average;
            case 17:
                return R.string.share_card_tone_generous;
            case 18:
                return R.string.share_card_tone_balanced;
            case 19:
                return R.string.share_card_tone_tough;
            case 20:
                return R.string.share_card_separator;
            case 21:
                return R.string.share_card_admit_one;
            case 22:
                return R.string.share_card_ticket_rating;
            case 23:
                return R.string.share_card_ticket_watched;
            case 24:
                return R.string.share_card_list_separator;
            case 25:
                return R.string.share_card_list_last;
            case 26:
                return R.string.share_card_genre_sentence;
            case 27:
                return R.string.share_card_half_first;
            case 28:
                return R.string.share_card_half_second;
            case 29:
                return R.string.share_card_lately;
            case 30:
                return R.string.share_card_top_genre;
            case 31:
                return R.string.share_card_avg_rating;
            case 32:
                return R.string.share_card_total_watch_time;
            case 33:
                return R.string.share_card_thanks;
            case 34:
                return R.string.share_card_most_watched;
            case 35:
                return R.string.share_card_this_week;
            case 36:
                return R.string.share_card_range;
            case 37:
                return R.string.share_card_hours_minutes;
            case 38:
                return R.string.share_card_month_active;
            case 39:
                return R.plurals.share_card_what_season;
            case 40:
                return R.plurals.share_card_about_days;
            case 41:
                return R.plurals.share_card_movies;
            case 42:
                return R.plurals.share_card_episodes;
            case 43:
                return R.plurals.share_card_days_unit;
            case 44:
                return R.plurals.share_card_top_genres;
            case 45:
                return R.plurals.share_card_hero_sentence;
            case 46:
                return R.plurals.share_card_heatmap_title;
            case 47:
                return R.plurals.share_card_heatmap_streak;
            case 48:
                return R.plurals.share_card_lately_note;
            case 49:
                return R.plurals.share_card_receipt_more;
            case 50:
                return R.plurals.share_card_week_note;
            case 51:
                return R.plurals.share_card_movies_count;
            case 52:
                return R.plurals.share_card_episodes_count;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final float H(float f2) {
        float f3 = f2 % 6.0f;
        return z((f3 - 5.0f) / 0.35f) + ((z((f3 - 0.4f) / 0.35f) - z((f3 - 2.2f) / 0.35f)) - z((f3 - 3.2f) / 0.35f));
    }

    public static final float I(float f2, float f3, float f4, float f5) {
        float f6 = (f2 % 6.0f) - f3;
        if (f6 < (-f4) || f6 > f5) {
            return 0.0f;
        }
        return f6 < 0.0f ? z((f6 + f4) / f4) : 1.0f - z(f6 / f5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x007e A[RETURN] */
    public static final int J(ha0 ha0Var) {
        ha0Var.getClass();
        String str = ha0Var.a;
        switch (str.hashCode()) {
            case -1823622922:
                if (str.equals("late_show")) {
                    return R.string.app_icon_name_late_show;
                }
                return R.string.app_icon_name_classic;
            case -1801029798:
                if (str.equals("golden_hour")) {
                    return R.string.app_icon_name_golden_hour;
                }
                return R.string.app_icon_name_classic;
            case -1282096775:
                if (str.equals("premiere")) {
                    return R.string.app_icon_name_premiere;
                }
                return R.string.app_icon_name_classic;
            case -410232701:
                if (str.equals("straw_hat")) {
                    return R.string.app_icon_name_straw_hat;
                }
                return R.string.app_icon_name_classic;
            case -394473095:
                if (str.equals("popcorn")) {
                    return R.string.app_icon_name_popcorn;
                }
                return R.string.app_icon_name_classic;
            case -338209641:
                if (str.equals("green_room")) {
                    return R.string.app_icon_name_green_room;
                }
                return R.string.app_icon_name_classic;
            case 3387050:
                if (str.equals("noir")) {
                    return R.string.app_icon_name_noir;
                }
                return R.string.app_icon_name_classic;
            case 853620882:
                str.equals("classic");
                return R.string.app_icon_name_classic;
            case 1019817321:
                if (str.equals("afterglow")) {
                    return R.string.app_icon_name_afterglow;
                }
                return R.string.app_icon_name_classic;
            case 2082928449:
                if (str.equals("film_element")) {
                    return R.string.app_icon_name_film_element;
                }
                return R.string.app_icon_name_classic;
            default:
                return R.string.app_icon_name_classic;
        }
    }

    public static final float K(float f2, float f3, int i2) {
        return lra.D(f2 / 6.0f, i2, f3, 6.2831855f);
    }

    public static /* synthetic */ float L(float f2, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        return K(f2, 0.0f, i2);
    }

    public static final float M(float f2, float f3, float f4) {
        return Math.max(0.0f, 1.0f - (Math.abs(f2 - f3) / (f4 / 2.0f)));
    }

    public static final wt1 N(m1g m1gVar, int i2) {
        m1gVar.getClass();
        return new wt1(ul8.L(m1gVar, i2));
    }

    public static String O(int i2) {
        if (i2 != -1) {
            return i2 != 0 ? String.valueOf(i2) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    public static void P(AccessibilityEvent accessibilityEvent, boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            o4.s(accessibilityEvent, z);
        }
    }

    public static final sr9 Q(ut5 ut5Var) {
        return new szg(ut5Var);
    }

    public static final float R(float f2, float f3, float f4) {
        float fT = zsk.t(((f2 % 6.0f) - f3) / (f4 - f3), 0.0f, 1.0f) - 1.0f;
        return b3.b(fT, 1.70158f, fT, (2.70158f * fT * fT * fT) + 1.0f);
    }

    public static final float S(float f2, float f3, float f4) {
        return zsk.t(((f2 % 6.0f) - f3) / (f4 - f3), 0.0f, 1.0f);
    }

    public static final Map T(Map map) {
        map.getClass();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            beg begVar = (beg) entry.getValue();
            arrayList.add(new k3b(str, jk8.S(new k3b("value", begVar.b), new k3b("updated_at_ms", Long.valueOf(begVar.d.getTime())))));
        }
        return jk8.b0(arrayList);
    }

    public static final float U(float f2, float f3, int i2) {
        return (float) Math.sin(K(f2, f3, i2));
    }

    public static /* synthetic */ float V(float f2, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        return U(f2, 0.0f, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:45:0x0132  */
    public static final void a(ha0 ha0Var, float f2, sr9 sr9Var, uu5 uu5Var, int i2) {
        k3b k3bVar;
        ha0Var.getClass();
        uu5Var.k0(1851107550);
        int i3 = i2 | (uu5Var.i(ha0Var) ? 4 : 2) | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            switch (ha0Var.a) {
                case "late_show":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_late_show_background), Integer.valueOf(R.drawable.ic_launcher_late_show_foreground));
                    break;
                case "golden_hour":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_golden_hour_background), Integer.valueOf(R.drawable.ic_launcher_golden_hour_foreground));
                    break;
                case "premiere":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_premiere_background), Integer.valueOf(R.drawable.ic_launcher_premiere_foreground));
                    break;
                case "straw_hat":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_straw_hat_background), Integer.valueOf(R.drawable.ic_launcher_straw_hat_foreground));
                    break;
                case "popcorn":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_popcorn_background), Integer.valueOf(R.drawable.ic_launcher_popcorn_foreground));
                    break;
                case "green_room":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_green_room_background), Integer.valueOf(R.drawable.ic_launcher_green_room_foreground));
                    break;
                case "noir":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_noir_background), Integer.valueOf(R.drawable.ic_launcher_noir_foreground));
                    break;
                case "afterglow":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_afterglow_background), Integer.valueOf(R.drawable.ic_launcher_afterglow_foreground));
                    break;
                case "film_element":
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_film_element_background), Integer.valueOf(R.drawable.ic_launcher_film_element_foreground));
                    break;
                default:
                    k3bVar = new k3b(Integer.valueOf(R.drawable.ic_launcher_classic_background), Integer.valueOf(R.drawable.ic_launcher_classic_foreground));
                    break;
            }
            int iIntValue = ((Number) k3bVar.q).intValue();
            int iIntValue2 = ((Number) k3bVar.t).intValue();
            float f3 = (0.28f * f2) + 0.0f;
            sr9 sr9VarG = dtk.g(ttf.p(sr9Var, f2), new z3g(f3, f3, f3, f3));
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            sr9 sr9VarL = ttf.l(pr9.q, (1.5f * f2) + 0.0f);
            dq4.d(ck7.O(iIntValue, 0, uu5Var), null, sr9VarL, null, null, 0.0f, null, uu5Var, 56, 120);
            dq4.d(ck7.O(iIntValue2, 0, uu5Var), null, sr9VarL, null, null, 0.0f, null, uu5Var, 56, 120);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hm((Object) ha0Var, f2, (Object) sr9Var, i2, (byte) 1);
        }
    }

    public static final void b(bb0 bb0Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        boolean z;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-739892268);
        int i3 = i2 | (uu5Var2.g(bb0Var) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 16.0f, 0.0f, 16.0f, 12.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            dq4.a(s6e.Y(pr9Var), new ee0(12.0f, true, new ds()), new ee0(16.0f, true, new ds()), null, 0, 0, ul8.N(-1839865575, new qa0((Object) bb0Var, gt5Var, et5Var, b2), uu5Var2), uu5Var2, 1572870, 56);
            if (bb0Var.b) {
                z = true;
                uu5Var2.i0(-866216060);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-866503709);
                String strD0 = ual.d0(R.string.app_icon_locked_hint, uu5Var2);
                zk4 zk4Var = sl8.a;
                z = true;
                r4h.b(strD0, leg.J0(pr9Var, 0.0f, 16.0f, 0.0f, 0.0f, 13), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 0, 131064);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(z);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(bb0Var, gt5Var, et5Var, i2, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00dd  */
    public static final void c(gt5 gt5Var, eb0 eb0Var, uu5 uu5Var, int i2) {
        gt5 gt5Var2;
        byte b2;
        eb0 eb0Var2;
        eb0 eb0Var3;
        boolean z;
        sr9 sr9VarB;
        String strD0;
        long j;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-260681352);
        int i3 = i2 | (uu5Var2.i(gt5Var) ? 4 : 2) | 16;
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var2.d0();
            if ((i2 & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                eb0Var3 = (eb0) d26.R(r1d.a(eb0.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var2.b0();
                eb0Var3 = eb0Var;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(eb0Var3.e, uu5Var2);
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            Object[] objArr = new Object[0];
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new q10((byte) 7);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var2, 48);
            wzi wziVarA2 = zl9.a(uu5Var2);
            gba gbaVar = (gba) d26.R(r1d.a(gba.class), wziVarA2, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA2), uu5Var2);
            Set set = (Set) zsk.B(gbaVar.c, uu5Var2).getValue();
            set.getClass();
            Set set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z = false;
            } else {
                Iterator it = set2.iterator();
                if (it.hasNext()) {
                    ((uaa) it.next()).getClass();
                    z = true;
                } else {
                    z = false;
                }
            }
            Boolean bool = (Boolean) e4aVar.getValue();
            bool.booleanValue();
            boolean zG = uu5Var2.g(e4aVar) | uu5Var2.i(gbaVar);
            Object objT2 = uu5Var2.T();
            byte b3 = 3;
            ja3 ja3Var = null;
            if (zG || objT2 == jy1Var) {
                objT2 = new p6(b3, ja3Var, gbaVar, e4aVar);
                uu5Var2.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var2, bool);
            String strD1 = ual.d0(R.string.new_feature_badge, uu5Var2);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            boolean zG2 = uu5Var2.g(e4aVar);
            Object objT3 = uu5Var2.T();
            if (zG2 || objT3 == jy1Var) {
                objT3 = new rd(e4aVar, (byte) 3);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarQ = ayc.q(sr9VarF2, false, null, null, (et5) objT3, 15);
            if (z) {
                uu5Var2.i0(-1830753993);
                boolean zG3 = uu5Var2.g(strD1);
                Object objT4 = uu5Var2.T();
                if (zG3 || objT4 == jy1Var) {
                    objT4 = new u6(strD1, (byte) 5);
                    uu5Var2.t0(objT4);
                }
                sr9VarB = a8e.b(pr9Var, false, (gt5) objT4);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1830752522);
                uu5Var2.r(false);
                sr9VarB = pr9Var;
            }
            sr9 sr9VarF1 = leg.F0(sr9VarQ.K(sr9VarB), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            rs6.a(o7g.c0(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            r4h.b(ual.d0(R.string.app_icon_title, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).j, uu5Var, 0, 0, 131066);
            bb0 bb0Var = (bb0) e4aVarB.getValue();
            if (bb0Var == null) {
                uu5Var.i0(2046672461);
                uu5Var.r(false);
                strD0 = null;
            } else {
                uu5Var.i0(2046672462);
                strD0 = ual.d0(J(bb0Var.a), uu5Var);
                uu5Var.r(false);
            }
            if (strD0 == null) {
                strD0 = cg5.l(uu5Var, -211070671, R.string.app_icon_summary, uu5Var, false);
            } else {
                uu5Var.i0(-211073120);
                uu5Var.r(false);
            }
            String str = strD0;
            t5h t5hVar = akd.o(uu5Var).l;
            if (((bb0) e4aVarB.getValue()) != null) {
                uu5Var.i0(2046897894);
                j = ((hc2) uu5Var.k(p6h.g)).i;
                uu5Var.r(false);
            } else {
                uu5Var.i0(2046987360);
                j = akd.n(uu5Var).s;
                uu5Var.r(false);
            }
            r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            if (z) {
                uu5Var2.i0(1357060627);
                waa.b("app_icon_row", leg.J0(pr9Var, 0.0f, 0.0f, 8.0f, 0.0f, 11), uu5Var2, 6, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1357180752);
                uu5Var2.r(false);
            }
            rs6.a(gq4.R(), null, a7e.J0(ttf.p(pr9Var, 24.0f), ((Boolean) e4aVar.getValue()).booleanValue(), uu5Var2), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            uu5Var2.r(true);
            b2 = 6;
            gt5Var2 = gt5Var;
            ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(null, 15).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), qr4.m(null, 15).a(qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2)), null, ul8.N(1057580998, new vh(e4aVarB, (Object) eb0Var3, (Object) l76Var, (qt5) gt5Var, (byte) 2), uu5Var2), uu5Var2, 1572870, 18);
            uu5Var2.r(true);
            eb0Var2 = eb0Var3;
        } else {
            gt5Var2 = gt5Var;
            b2 = 6;
            uu5Var2.b0();
            eb0Var2 = eb0Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6(gt5Var2, eb0Var2, i2, b2);
        }
    }

    public static final void d(ha0 ha0Var, boolean z, boolean z2, et5 et5Var, uu5 uu5Var, int i2) {
        long j;
        pr9 pr9Var;
        sr9 sr9VarI0;
        pr9 pr9Var2;
        boolean z3;
        uu5 uu5Var2;
        long j2;
        uu5 uu5Var3 = uu5Var;
        ha0Var.getClass();
        et5Var.getClass();
        uu5Var3.k0(-1316248326);
        int i3 = i2 | (uu5Var3.i(ha0Var) ? 4 : 2) | (uu5Var3.h(z) ? 32 : 16) | (uu5Var3.h(z2) ? 256 : 128) | (uu5Var3.i(et5Var) ? 2048 : 1024);
        if (uu5Var3.Y(i3 & 1, (i3 & 1171) != 1170)) {
            if (z) {
                uu5Var3.i0(2100717281);
                j = ((pl8) uu5Var3.k(sl8.a)).a.a;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(2100717893);
                uu5Var3.r(false);
                j = 0;
            }
            zz zzVarA = lsf.a(j, ayc.o0(200, 0, null, 6), "appIconRing", uu5Var3, 384, 8);
            pr9 pr9Var3 = pr9.q;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.t(pr9Var3, 72.0f));
            if (z2) {
                uu5Var3.i0(698087485);
                sr9VarI0 = ayc.q(sr9VarH, false, ual.d0(R.string.app_icon_lapsed_cta, uu5Var3), new hgd(0), et5Var, 9);
                uu5Var3.r(false);
                pr9Var = pr9Var3;
            } else {
                uu5Var3.i0(698291868);
                uu5Var3.r(false);
                pr9Var = pr9Var3;
                sr9VarI0 = u6e.i0(sr9VarH, z, false, new hgd(3), et5Var, 10);
            }
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var3, 48);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarI0);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z4 = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            sr9 sr9VarF1 = leg.F0(ual.d(ttf.p(pr9Var, 70.0f), 2.0f, ((wl2) zzVarA.getValue()).a, new z3g(20.92f, 20.92f, 20.92f, 20.92f)), 3.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarF1);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF2);
            a(ha0Var, 64.0f, h8e.k(pr9Var, z2 ? 0.45f : 1.0f), uu5Var3, (i3 & 14) | 48);
            if (z2) {
                uu5Var3.i0(-397361490);
                z3 = false;
                pr9Var2 = pr9Var;
                uu5Var2 = uu5Var;
                gjg.a(yn1.a.a(pr9Var, xe8.C), new z3g(8.0f, 8.0f, 8.0f, 8.0f), ((pl8) uu5Var3.k(sl8.a)).a.H, 0L, 0.0f, 0.0f, null, ihk.d, uu5Var2, 12582912, 120);
                uu5Var2.r(false);
            } else {
                pr9Var2 = pr9Var;
                z3 = false;
                uu5Var2 = uu5Var3;
                uu5Var2.i0(-396765236);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            String strD0 = ual.d0(J(ha0Var), uu5Var2);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.o;
            if (z) {
                uu5Var2.i0(1676671671);
                j2 = ((pl8) uu5Var2.k(zk4Var)).a.a;
            } else {
                uu5Var2.i0(1676672921);
                j2 = ((pl8) uu5Var2.k(zk4Var)).a.q;
            }
            uu5Var2.r(z3);
            r4h.b(strD0, leg.J0(pr9Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), j2, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 2, 0, null, t5hVar, uu5Var, 0, 24960, 109560);
            uu5Var3 = uu5Var;
            uu5Var3.r(true);
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new za0(ha0Var, z, z2, et5Var, i2, (byte) 0);
        }
    }

    public static final void e(ejh ejhVar, dw6 dw6Var, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        sr9 sr9VarD;
        boolean z2;
        boolean z3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1456774492);
        int i3 = i2 | (uu5Var2.i(ejhVar) ? 4 : 2) | (uu5Var2.e(dw6Var.ordinal()) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | (uu5Var2.i(et5Var2) ? 16384 : 8192);
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            float f2 = dw6Var == dw6.t ? 0.6666667f : 1.7777778f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(d26.f(f2, pr9Var, false), z3gVar);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarG, wl2.c(0.5f, ((pl8) uu5Var2.k(zk4Var)).a.r), qt.e);
            if (z) {
                uu5Var2.i0(1876107319);
                sr9VarD = ual.d(pr9Var, 2.0f, ((pl8) uu5Var2.k(zk4Var)).a.a, z3gVar);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1876213742);
                uu5Var2.r(false);
                sr9VarD = pr9Var;
            }
            sr9 sr9VarS = ayc.s(sr9VarW.K(sr9VarD), false, null, null, null, et5Var2, et5Var, 239);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarS);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z4 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            String strA = ejhVar.a("w500");
            if (strA == null) {
                uu5Var2.i0(-761214319);
                uu5Var2.r(false);
                z2 = false;
            } else {
                uu5Var2.i0(-761214318);
                hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                hv6Var.c = strA;
                z2 = false;
                qgl.a(hv6Var.a(), ual.d0(R.string.cd_image_thumbnail, uu5Var2), ttf.d(pr9Var, 1.0f), s73.a, uu5Var, 1573248, 1976);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            if (z) {
                uu5Var2.i0(-760813860);
                sr9 sr9VarW2 = v76.w(ttf.p(leg.F0(yn1.a.a(pr9Var, xe8.w), 12.0f), 28.0f), ((pl8) uu5Var2.k(zk4Var)).a.a, khd.a);
                wa9 wa9VarC2 = tn1.c(xe8.y, z2);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW2);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC2);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                rs6.a(ul8.A(), ual.d0(R.string.item_selected, uu5Var2), ttf.p(pr9Var, 18.0f), ((pl8) uu5Var2.k(zk4Var)).a.b, uu5Var2, 384, 0);
                z3 = true;
                uu5Var2.r(true);
                uu5Var2.r(z2);
            } else {
                z3 = true;
                uu5Var2.i0(-760191132);
                uu5Var2.r(z2);
            }
            uu5Var2.r(z3);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((Object) ejhVar, (Object) dw6Var, z, et5Var, et5Var2, i2, (byte) 2);
        }
    }

    public static final void f(mg0 mg0Var, et5 et5Var, vt5 vt5Var, uu5 uu5Var, int i2) {
        dw6 dw6Var;
        ws4 ws4Var;
        jy1 jy1Var;
        Object haVar;
        String str;
        mg0 mg0Var2 = mg0Var;
        uu5 uu5Var2 = uu5Var;
        mg0Var2.getClass();
        int i3 = mg0Var2.d;
        et5Var.getClass();
        vt5Var.getClass();
        uu5Var2.k0(1126024119);
        int i4 = i2 | (uu5Var2.i(mg0Var2) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(vt5Var) ? 256 : 128);
        if (uu5Var2.Y(i4 & 1, (i4 & 147) != 146)) {
            e4a e4aVarB = zsk.B(mg0Var2.h, uu5Var2);
            ws4 ws4Var2 = dw6.w;
            dw6 dw6Var2 = ((cg0) e4aVarB.getValue()).a;
            boolean zI = uu5Var2.i(mg0Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (zI || objT == jy1Var2) {
                dw6Var = dw6Var2;
                ws4Var = ws4Var2;
                jy1Var = jy1Var2;
                un unVar = new un(1, mg0Var, mg0.class, "selectTab", "selectTab(Lcom/cinopsys/movieshows/ui/screens/detail/image/ImageType;)V", 0, (byte) 2);
                mg0Var2 = mg0Var;
                uu5Var2.t0(unVar);
                objT = unVar;
            } else {
                dw6Var = dw6Var2;
                ws4Var = ws4Var2;
                jy1Var = jy1Var2;
            }
            qx3 qx3VarH = mbc.h(ws4Var, dw6Var, (gt5) ((fu5) objT), uu5Var2);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = cg5.f(uu5Var2);
            }
            cyf cyfVar = (cyf) objT2;
            Resources resources = (Resources) uu5Var2.k(st.c);
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = jn4.B(uu5Var2);
                uu5Var2.t0(objT3);
            }
            hc3 hc3Var = (hc3) objT3;
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = tl8.B(null);
                uu5Var2.t0(objT4);
            }
            e4a e4aVar = (e4a) objT4;
            boolean zI2 = uu5Var2.i(mg0Var2) | uu5Var2.i(hc3Var) | uu5Var2.i(resources);
            Object objT5 = uu5Var2.T();
            if (zI2 || objT5 == jy1Var) {
                haVar = new ha(mg0Var2, cyfVar, hc3Var, e4aVar, resources, null, (byte) 2);
                uu5Var2.t0(haVar);
            } else {
                haVar = objT5;
            }
            jn4.h((ut5) haVar, uu5Var2, woi.a);
            String strR = e77.R(mg0Var2.e, Integer.valueOf(i3), null, mg0Var2.f, uu5Var2, 384);
            String strP = e77.P(mg0Var2.e, Integer.valueOf(i3), null, mg0Var2.f, uu5Var, 384);
            dw6 dw6Var3 = (dw6) ws4Var.get(((c4b) qx3VarH.e.u).h());
            int iOrdinal = dw6Var3.ordinal();
            if (iOrdinal == 0) {
                str = strR;
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return;
                }
                str = strP;
            }
            Object objT6 = uu5Var.T();
            if (objT6 == jy1Var) {
                objT6 = tl8.B(null);
                uu5Var.t0(objT6);
            }
            e4a e4aVar2 = (e4a) objT6;
            l76 l76Var = (l76) uu5Var.k(x13.h);
            uu5Var.i0(-222463648);
            int iQ = kk8.Q(rl2.t0(ws4Var, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            g2 g2Var = new g2(ws4Var);
            while (g2Var.hasNext()) {
                Object next = g2Var.next();
                linkedHashMap.put(next, pl7.a(0, 3, uu5Var));
            }
            uu5Var.r(false);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            float f2 = zBooleanValue ? m26.e : 0.0f;
            ea6 ea6VarQ = n86.q(uu5Var);
            cz2 cz2VarN = ul8.N(1835179243, new aj((Object) mg0Var2, (Object) qx3VarH, (Object) ws4Var, (Object) e4aVarB, (byte) 3), uu5Var);
            cz2 cz2VarN2 = ul8.N(990539131, new sf0(ea6VarQ, (ml7) jk8.R(dw6Var3, linkedHashMap), zBooleanValue, cz2VarN, f2, et5Var, str, mg0Var, dw6Var3, e4aVar2), uu5Var);
            cz2 cz2VarN3 = ul8.N(-417186819, new tf0(cyfVar, (byte) 0), uu5Var);
            cz2 cz2VarN4 = ul8.N(-1269870074, new uf0(zBooleanValue, cz2VarN, qx3VarH, ea6VarQ, ws4Var, strR, strP, linkedHashMap, l76Var, mg0Var, vt5Var, e4aVarB), uu5Var);
            uu5Var2 = uu5Var;
            p7b.s(null, cz2VarN2, null, cz2VarN3, null, 0, 0L, 0L, null, cz2VarN4, uu5Var2, 805309488, 501);
            dw6 dw6Var4 = (dw6) e4aVar2.getValue();
            if (dw6Var4 == null) {
                uu5Var2.i0(1700394463);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1700394464);
                ick.c(n86.d.a(n86.m(ea6VarQ, uu5Var2)), ul8.N(-1580072505, new g5((Object) dw6Var4, (Object) mg0Var, (Object) e4aVar2, (byte) 7), uu5Var2), uu5Var2, 56);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(mg0Var, et5Var, vt5Var, false, i2, (byte) 8);
        }
    }

    public static final void g(cyf cyfVar, hc3 hc3Var, e4a e4aVar, Resources resources, mg0 mg0Var, int i2, dw6 dw6Var, String str, boolean z) {
        u97 u97Var = (u97) e4aVar.getValue();
        if (u97Var != null) {
            u97Var.l(null);
        }
        wxf wxfVar = (wxf) cyfVar.b.getValue();
        if (wxfVar != null) {
            ((zxf) wxfVar).a();
        }
        e4aVar.setValue(i53.A(hc3Var, null, null, new bg0(cyfVar, resources, i2, mg0Var, dw6Var, str, z, null), 3));
    }

    public static final void h(rl0 rl0Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        boolean z;
        uu5 uu5Var2 = uu5Var;
        rl0Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var2.k0(996888143);
        int i3 = i2 | (uu5Var2.i(rl0Var) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            e4a e4aVarB = zsk.B(rl0Var.i, uu5Var2);
            Boolean boolValueOf = Boolean.valueOf(((nl0) e4aVarB.getValue()).b);
            boolean zG = uu5Var2.g(e4aVarB) | ((i3 & 112) == 32);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new ml0(et5Var, e4aVarB, (ja3) null, b2);
                uu5Var2.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var2, boolValueOf);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), akd.n(uu5Var2).n, qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            pg1 pg1Var = xe8.H;
            pp6 pp6Var = jn4.e;
            sr9 sr9VarF1 = leg.F0(pr9Var, 32.0f);
            bo2 bo2VarA = zn2.a(pp6Var, pg1Var, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            if (((nl0) e4aVarB.getValue()).a) {
                uu5Var2.i0(-1261336707);
                r4c.a(ttf.p(pr9Var, 64.0f), akd.n(uu5Var2).a, 0.0f, 0L, 0, 0.0f, uu5Var2, 6, 60);
                z = true;
                r4h.b(fk2.l(24.0f, R.string.signing_in, uu5Var2, uu5Var2, pr9Var), null, akd.n(uu5Var2).o, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).h, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                if (((nl0) e4aVarB.getValue()).b) {
                    uu5Var2.i0(-1260761223);
                    rs6.a(ez1.u(), ual.d0(R.string.success, uu5Var2), ttf.p(pr9Var, 64.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 384, 0);
                    r4h.b(fk2.l(24.0f, R.string.welcome, uu5Var2, uu5Var2, pr9Var), null, akd.n(uu5Var2).o, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).e, uu5Var, 0, 0, 131066);
                    r4h.b(fk2.l(8.0f, R.string.signed_in_success, uu5Var, uu5Var, pr9Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).j, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else if (((nl0) e4aVarB.getValue()).c != null) {
                    uu5Var2.i0(-1259728520);
                    jw6 jw6VarB = lt4.a;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Filled.Error", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVarI = tb2.i(12.0f, 2.0f);
                        q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
                        q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
                        q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
                        q6bVarI.c();
                        q6bVarI.j(13.0f, 17.0f);
                        q6bVarI.g(-2.0f);
                        q6bVarI.o(-2.0f);
                        q6bVarI.g(2.0f);
                        q6bVarI.o(2.0f);
                        q6bVarI.c();
                        q6bVarI.j(13.0f, 13.0f);
                        q6bVarI.g(-2.0f);
                        q6bVarI.h(11.0f, 7.0f);
                        q6bVarI.g(2.0f);
                        q6bVarI.o(6.0f);
                        q6bVarI.c();
                        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        lt4.a = jw6VarB;
                    }
                    rs6.a(jw6VarB, ual.d0(R.string.error, uu5Var2), ttf.p(pr9Var, 64.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 384, 0);
                    r4h.b(fk2.l(24.0f, R.string.sign_in_failed, uu5Var2, uu5Var2, pr9Var), null, akd.n(uu5Var2).o, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).e, uu5Var, 0, 0, 131066);
                    ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
                    String strL = ((nl0) e4aVarB.getValue()).c;
                    if (strL == null) {
                        strL = cg5.l(uu5Var, 2037596666, R.string.error_occurred, uu5Var, false);
                    } else {
                        uu5Var.i0(2037596201);
                        uu5Var.r(false);
                    }
                    r4h.b(strL, null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 0, 0, 130042);
                    ayc.k(uu5Var, ttf.h(pr9Var, 32.0f));
                    s1b s1bVar = qr1.a;
                    rpe.j(et5Var2, null, false, new z3g(8.0f, 8.0f, 8.0f, 8.0f), qr1.b(akd.n(uu5Var).a, akd.n(uu5Var).b, 0L, 0L, uu5Var, 12), null, null, null, null, f81.l, uu5Var, ((i3 >> 6) & 14) | 805306368, 486);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1258185681);
                    uu5Var2.r(false);
                }
                z = true;
            }
            uu5Var2.r(z);
            uu5Var2.r(z);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(rl0Var, et5Var, et5Var2, false, i2, (byte) 9);
        }
    }

    public static final void i(sr9 sr9Var, gfd gfdVar, vt5 vt5Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        vt5Var.getClass();
        uu5Var.k0(1819794447);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(gfdVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.i(vt5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                sr9Var = pr9.q;
            }
            if (i6 != 0) {
                gfdVar = null;
            }
            vp5.c(ul8.N(234074522, new g5((Object) gfdVar, (Object) sr9Var, (Object) vt5Var, (byte) 17), uu5Var), uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        sr9 sr9Var2 = sr9Var;
        gfd gfdVar2 = gfdVar;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new st0((byte) 1, i2, i3, (Object) sr9Var2, (Object) gfdVar2, (Object) vt5Var);
        }
    }

    public static final void j(lke lkeVar, fz1 fz1Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        nz1 nz1Var = lkeVar.b;
        uu5Var2.k0(1308025912);
        int i3 = (uu5Var2.g(lkeVar) ? 4 : 2) | i2 | (uu5Var2.g(fz1Var) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            d17 d17VarW = dq4.w(nz1Var);
            vub vubVarP = fke.p(lkeVar, fz1Var);
            boolean z = lkeVar.a == bz1.v;
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), g9h.n(nz1Var), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            fke.f(lkeVar, fz1Var, vubVarP, 0L, uu5Var2, i3 & 126, 8);
            g9h.e(vubVarP, null, false, ul8.N(-296736567, new sg1(lkeVar, fz1Var, d17VarW, z, (byte) 0), uu5Var2), uu5Var, 3072, 6);
            uu5Var2 = uu5Var;
            fke.d(lkeVar, vubVarP.c, d17VarW.b, null, uu5Var2, i3 & 14, 8);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tg1(lkeVar, fz1Var, i2, b2);
        }
    }

    public static final void k(vx5 vx5Var, tm tmVar, cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        uu5Var.k0(227045628);
        int i5 = (uu5Var.g(vx5Var) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        byte b2 = 16;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (uu5Var.g(tmVar) ? 32 : 16);
        }
        if ((i4 & 147) == 146 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            if (i6 != 0) {
                tmVar = tm.c;
            }
            uu5Var.j0(1849434622);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = rn1.z;
                uu5Var.t0(objT);
            }
            uu5Var.r(false);
            et5 et5Var = (et5) ((fu5) objT);
            uu5Var.j0(-683746039);
            uu5Var.j0(-548224868);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(new nz(b2), uu5Var, vx5Var);
            tl8.P(new nz((byte) 17), uu5Var, tmVar);
            cz2Var.p(uu5Var, 6);
            uu5Var.r(true);
            uu5Var.r(false);
            uu5Var.r(false);
        }
        tm tmVar2 = tmVar;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0((byte) 2, i2, i3, vx5Var, tmVar2, cz2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x013a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0145  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void l(String str, et5 et5Var, et5 et5Var2, String str2, boolean z, uu5 uu5Var, int i2, int i3) {
        int i4;
        Object obj;
        Object obj2;
        Object obj3;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        Object obj4;
        boolean z4;
        f0d f0dVarW;
        ja3 ja3Var;
        Object obj5;
        xqe xqeVarJ;
        Object objT;
        Object obj6;
        Object objT2;
        e4a e4aVar;
        boolean zG;
        Object objT3;
        Object objT4;
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1325055702);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            obj = et5Var;
            i4 |= uu5Var.i(obj) ? 32 : 16;
        } else {
            obj = et5Var;
        }
        if ((i2 & 384) == 0) {
            obj2 = et5Var2;
            i4 |= uu5Var.i(obj2) ? 256 : 128;
        } else {
            obj2 = et5Var2;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                obj3 = str2;
                i4 |= uu5Var.g(obj3) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                if ((i4 & 9363) != 9362) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i4 & 1, z3)) {
                    ja3Var = null;
                    if (i7 != 0) {
                        obj5 = null;
                    } else {
                        obj5 = obj3;
                    }
                    if (i5 != 0) {
                        z2 = false;
                    }
                    xqeVarJ = i53.J(6, 2, null, uu5Var);
                    objT = uu5Var.T();
                    obj6 = a13.a;
                    if (objT == obj6) {
                        objT = jn4.B(uu5Var);
                        uu5Var.t0(objT);
                    }
                    hc3 hc3Var = (hc3) objT;
                    objT2 = uu5Var.T();
                    if (objT2 == obj6) {
                        objT2 = tl8.B(Boolean.FALSE);
                        uu5Var.t0(objT2);
                    }
                    e4aVar = (e4a) objT2;
                    zG = uu5Var.g(xqeVarJ) | ((i4 & 896) == 256);
                    objT3 = uu5Var.T();
                    if (zG || objT3 == obj6) {
                        objT3 = new c0((Object) xqeVarJ, (Object) e4aVar, obj2, ja3Var, (byte) 17);
                        uu5Var.t0(objT3);
                    }
                    jn4.h((ut5) objT3, uu5Var, xqeVarJ);
                    objT4 = uu5Var.T();
                    if (objT4 == obj6) {
                        objT4 = new rd(e4aVar, (byte) 18);
                        uu5Var.t0(objT4);
                    }
                    boolean z5 = z2;
                    qf2.a((et5) objT4, null, xqeVarJ, 0L, null, null, null, ul8.N(937714033, new tx1(obj5, str, hc3Var, xqeVarJ, z5, obj, e4aVar, (byte) 0), uu5Var), uu5Var, 12582918, 122);
                    obj4 = obj5;
                    z4 = z5;
                } else {
                    uu5Var.b0();
                    obj4 = obj3;
                    z4 = z2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ux1(str, et5Var, et5Var2, obj4, z4, i2, i3, (byte) 0);
                }
            }
            i4 |= 24576;
            z2 = z;
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i4 & 1, z3)) {
                ja3Var = null;
                if (i7 != 0) {
                    obj5 = null;
                } else {
                    obj5 = obj3;
                }
                if (i5 != 0) {
                    z2 = false;
                }
                xqeVarJ = i53.J(6, 2, null, uu5Var);
                objT = uu5Var.T();
                obj6 = a13.a;
                if (objT == obj6) {
                    objT = jn4.B(uu5Var);
                    uu5Var.t0(objT);
                }
                hc3 hc3Var2 = (hc3) objT;
                objT2 = uu5Var.T();
                if (objT2 == obj6) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT2);
                }
                e4aVar = (e4a) objT2;
                zG = uu5Var.g(xqeVarJ) | ((i4 & 896) == 256);
                objT3 = uu5Var.T();
                if (zG) {
                    objT3 = new c0((Object) xqeVarJ, (Object) e4aVar, obj2, ja3Var, (byte) 17);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new c0((Object) xqeVarJ, (Object) e4aVar, obj2, ja3Var, (byte) 17);
                    uu5Var.t0(objT3);
                }
                jn4.h((ut5) objT3, uu5Var, xqeVarJ);
                objT4 = uu5Var.T();
                if (objT4 == obj6) {
                    objT4 = new rd(e4aVar, (byte) 18);
                    uu5Var.t0(objT4);
                }
                boolean z6 = z2;
                qf2.a((et5) objT4, null, xqeVarJ, 0L, null, null, null, ul8.N(937714033, new tx1(obj5, str, hc3Var2, xqeVarJ, z6, obj, e4aVar, (byte) 0), uu5Var), uu5Var, 12582918, 122);
                obj4 = obj5;
                z4 = z6;
            } else {
                uu5Var.b0();
                obj4 = obj3;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ux1(str, et5Var, et5Var2, obj4, z4, i2, i3, (byte) 0);
            }
        }
        i4 |= 3072;
        obj3 = str2;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i4 & 1, z3)) {
                ja3Var = null;
                if (i7 != 0) {
                    obj5 = null;
                } else {
                    obj5 = obj3;
                }
                if (i5 != 0) {
                    z2 = false;
                }
                xqeVarJ = i53.J(6, 2, null, uu5Var);
                objT = uu5Var.T();
                obj6 = a13.a;
                if (objT == obj6) {
                    objT = jn4.B(uu5Var);
                    uu5Var.t0(objT);
                }
                hc3 hc3Var3 = (hc3) objT;
                objT2 = uu5Var.T();
                if (objT2 == obj6) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT2);
                }
                e4aVar = (e4a) objT2;
                zG = uu5Var.g(xqeVarJ) | ((i4 & 896) == 256);
                objT3 = uu5Var.T();
                if (zG) {
                    objT3 = new c0((Object) xqeVarJ, (Object) e4aVar, obj2, ja3Var, (byte) 17);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new c0((Object) xqeVarJ, (Object) e4aVar, obj2, ja3Var, (byte) 17);
                    uu5Var.t0(objT3);
                }
                jn4.h((ut5) objT3, uu5Var, xqeVarJ);
                objT4 = uu5Var.T();
                if (objT4 == obj6) {
                    objT4 = new rd(e4aVar, (byte) 18);
                    uu5Var.t0(objT4);
                }
                boolean z7 = z2;
                qf2.a((et5) objT4, null, xqeVarJ, 0L, null, null, null, ul8.N(937714033, new tx1(obj5, str, hc3Var3, xqeVarJ, z7, obj, e4aVar, (byte) 0), uu5Var), uu5Var, 12582918, 122);
                obj4 = obj5;
                z4 = z7;
            } else {
                uu5Var.b0();
                obj4 = obj3;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ux1(str, et5Var, et5Var2, obj4, z4, i2, i3, (byte) 0);
            }
        }
        i4 |= 24576;
        z2 = z;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i4 & 1, z3)) {
            ja3Var = null;
            if (i7 != 0) {
                obj5 = null;
            } else {
                obj5 = obj3;
            }
            if (i5 != 0) {
                z2 = false;
            }
            xqeVarJ = i53.J(6, 2, null, uu5Var);
            objT = uu5Var.T();
            obj6 = a13.a;
            if (objT == obj6) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3 hc3Var4 = (hc3) objT;
            objT2 = uu5Var.T();
            if (objT2 == obj6) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            e4aVar = (e4a) objT2;
            zG = uu5Var.g(xqeVarJ) | ((i4 & 896) == 256);
            objT3 = uu5Var.T();
            if (zG) {
                objT3 = new c0((Object) xqeVarJ, (Object) e4aVar, obj2, ja3Var, (byte) 17);
                uu5Var.t0(objT3);
            } else {
                objT3 = new c0((Object) xqeVarJ, (Object) e4aVar, obj2, ja3Var, (byte) 17);
                uu5Var.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var, xqeVarJ);
            objT4 = uu5Var.T();
            if (objT4 == obj6) {
                objT4 = new rd(e4aVar, (byte) 18);
                uu5Var.t0(objT4);
            }
            boolean z8 = z2;
            qf2.a((et5) objT4, null, xqeVarJ, 0L, null, null, null, ul8.N(937714033, new tx1(obj5, str, hc3Var4, xqeVarJ, z8, obj, e4aVar, (byte) 0), uu5Var), uu5Var, 12582918, 122);
            obj4 = obj5;
            z4 = z8;
        } else {
            uu5Var.b0();
            obj4 = obj3;
            z4 = z2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ux1(str, et5Var, et5Var2, obj4, z4, i2, i3, (byte) 0);
        }
    }

    public static final void m(cna cnaVar, um umVar, cz2 cz2Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(-1090171650);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? uu5Var.g(cnaVar) : uu5Var.i(cnaVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(umVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        boolean z = true;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = (i3 & 112) == 32;
            if ((i3 & 14) != 4 && ((i3 & 8) == 0 || !uu5Var.g(cnaVar))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objT = uu5Var.T();
            if (z3 || objT == a13.a) {
                objT = new z66(umVar, cnaVar);
                uu5Var.t0(objT);
            }
            ww.a((z66) objT, null, new rnb(1920, false, false), cz2Var, uu5Var, ((i3 << 3) & 7168) | 384, 2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) cnaVar, (Object) umVar, (Object) cz2Var, i2, (byte) 1);
        }
    }

    public static final void n(lke lkeVar, String str, d17 d17Var, uub uubVar, uu5 uu5Var, int i2) {
        int i3;
        d17 d17Var2;
        uu5 uu5Var2;
        float fMin;
        int i4;
        int i5;
        String str2;
        float f2;
        int i6;
        boolean z;
        boolean z2;
        String str3;
        char c2;
        int i7;
        boolean z3;
        String str4 = str;
        uu5Var.k0(-676623155);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(lkeVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(str4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.g(d17Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? uu5Var.g(uubVar) : uu5Var.i(uubVar) ? 2048 : 1024;
        }
        int i8 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            Set set = fke.a;
            kn5 kn5Var = cki.a;
            c5h c5hVarS = zsk.S(0, 1, uu5Var);
            String str5 = lkeVar.n;
            String str6 = lkeVar.l;
            boolean z4 = lkeVar.a == bz1.v;
            boolean z5 = uubVar.d;
            boolean zG = ((i3 & 112) == 32) | uu5Var.g(str5) | uu5Var.h(z5) | uu5Var.h(z4);
            Object objT = uu5Var.T();
            double d2 = -0.02d;
            String str7 = str6;
            if (zG || objT == a13.a) {
                int length = str4.length();
                float f3 = 144.0f;
                if (length <= 3) {
                    fMin = 240.0f;
                } else if (length <= 5) {
                    fMin = 200.0f;
                } else {
                    fMin = length <= 7 ? 168.0f : 144.0f;
                }
                if (z4) {
                    fMin = Math.min(fMin, 206.0f);
                    i4 = 515;
                } else {
                    i4 = 561;
                }
                while (true) {
                    if (fMin <= f3) {
                        i5 = i3;
                        str2 = str5;
                        f2 = fMin;
                        i6 = i8;
                        z = z4;
                        z2 = z5;
                        str3 = str7;
                        c2 = ' ';
                        break;
                    }
                    Set set2 = fke.a;
                    kn5 kn5Var2 = cki.a;
                    t5h t5hVarM = g9h.m(new t5h(0L, 0L, null, null, kn5Var2, 0L, 0L, 0, 0, 0L, null, null, 0, 16777183), str4, fMin, d2);
                    str2 = str5;
                    int i9 = i8;
                    long jB = h63.b(i9, i9, i9, i9, 15);
                    int i10 = i4;
                    i5 = i3;
                    i6 = i9;
                    str3 = str7;
                    z2 = z5;
                    f2 = fMin;
                    z = z4;
                    c2 = ' ';
                    String str8 = str4;
                    c5h c5hVar = c5hVarS;
                    int i11 = (int) (c5h.a(c5hVar, str8, t5hVarM, false, 0, jB, null, null, 2004).c >> 32);
                    if (str2 != null) {
                        float f4 = f2 * 0.3f;
                        c5hVarS = c5hVar;
                        i7 = ((int) (c5h.a(c5hVarS, str2, fke.o(new t5h(0L, 0L, null, null, kn5Var2, 0L, 0L, 0, 0, 0L, null, null, 0, 16777183), f4, f4 * 1.2f, po5.A), false, 0, h63.b(i6, i6, i6, i6, 15), null, null, 2004).c >> 32)) + 18;
                    } else {
                        c5hVarS = c5hVar;
                        i7 = i6;
                    }
                    i4 = i10;
                    if (i11 + i7 <= i4) {
                        break;
                    }
                    fMin = f2 - 8.0f;
                    str4 = str;
                    i8 = i6;
                    i3 = i5;
                    str5 = str2;
                    str7 = str3;
                    z4 = z;
                    z5 = z2;
                    f3 = 144.0f;
                    d2 = -0.02d;
                }
                objT = Float.valueOf(z2 ? Math.min(f2, 144.0f) : f2);
                uu5Var.t0(objT);
            } else {
                i5 = i3;
                str2 = str5;
                i6 = 0;
                z = z4;
                z2 = z5;
                str3 = str7;
                c2 = ' ';
            }
            float fFloatValue = ((Number) objT).floatValue();
            t5h t5hVarO = fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y);
            String str9 = lkeVar.t;
            int i12 = (uubVar.a || ((k0) lkeVar.s).b() >= 2) ? 1 : i6;
            String strP = (i12 == 0 || z2 || z || str9 == null) ? str3 : lra.p(str3, " · ", str9);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, i6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z6 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z6) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            uu5Var2 = uu5Var;
            leg.I(strP, null, t5hVarO, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
            sr9 sr9VarH0 = leg.H0(pr9Var, 0.0f, 12.0f, 1);
            List list = g9h.a;
            sr9VarH0.getClass();
            str.getClass();
            sr9 sr9VarJ = qt.J(sr9VarH0, new e9h(fFloatValue, str));
            xhd xhdVarA = uhd.a(new ee0(18.0f, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            yk6 yk6Var = ym.a;
            d17Var2 = d17Var;
            leg.I(str, new rbk(yk6Var), g9h.m(new t5h(d17Var2.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), str, fFloatValue, -0.02d), null, 0, false, 1, 0, null, uu5Var2, ((i5 >> 3) & 14) | 1769472, 920);
            if (str2 == null) {
                uu5Var2.i0(-1530672813);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1530672812);
                float f5 = fFloatValue * 0.3f;
                leg.I(str2, new rbk(yk6Var), fke.o(new t5h(lkeVar.C << c2, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), f5, f5 * 1.2f, po5.A), null, 0, false, 1, 0, null, uu5Var2, 1572864, 952);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            if (i12 != 0 || z || str9 == null) {
                z3 = false;
                uu5Var2.i0(2037857803);
            } else {
                uu5Var2.i0(-1458284483);
                leg.I(str9, null, t5hVarO, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                z3 = false;
            }
            uu5Var2.r(z3);
            uu5Var2.r(true);
        } else {
            d17Var2 = d17Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((byte) 2, i2, (Object) lkeVar, (Object) str, (Object) d17Var2, (Object) uubVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void o(final cna cnaVar, final boolean z, final xad xadVar, final boolean z2, long j, final float f2, final sr9 sr9Var, uu5 uu5Var, final int i2, final int i3) {
        long j2;
        int i4;
        int i5;
        boolean z3;
        f0d f0dVarW;
        xad xadVar2;
        final boolean z4;
        og1 og1Var;
        boolean zH;
        Object objT;
        uu5Var.k0(-466280168);
        int i6 = i2 | (uu5Var.g(cnaVar) ? 4 : 2) | (uu5Var.e(xadVar.ordinal()) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024);
        if ((i3 & 16) == 0) {
            j2 = j;
            int i7 = uu5Var.f(j2) ? 16384 : 8192;
            int i8 = i6 | i7;
            if (uu5Var.g(sr9Var)) {
                i4 = 1048576;
            } else {
                i4 = 524288;
            }
            i5 = i8 | i4;
            if ((533651 & i5) != 533650) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) == 0 && !uu5Var.D()) {
                    uu5Var.b0();
                    if ((i3 & 16) != 0) {
                        i5 &= -57345;
                    }
                } else if ((i3 & 16) != 0) {
                    i5 &= -57345;
                    j2 = 9205357640488583168L;
                }
                uu5Var.s();
                xad xadVar3 = xad.t;
                xadVar2 = xad.q;
                if (z) {
                    k8e k8eVar = l7e.a;
                    if ((xadVar == xadVar2 || z2) && !(xadVar == xadVar3 && z2)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                } else {
                    k8e k8eVar2 = l7e.a;
                    if ((xadVar == xadVar2 || z2) && !(xadVar == xadVar3 && z2)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    og1Var = f81.b;
                } else {
                    og1Var = f81.a;
                }
                og1 og1Var2 = og1Var;
                int i9 = i5 & 14;
                zH = (i9 == 4) | uu5Var.h(z4);
                objT = uu5Var.T();
                if (zH || objT == a13.a) {
                    objT = new gt5() { // from class: fx
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            l8e l8eVar = (l8e) obj;
                            long jA = cnaVar.a();
                            l8eVar.b(l7e.a, new k7e(z ? y66.t : y66.u, jA, z4 ? j7e.q : j7e.u, (9223372034707292159L & jA) != 9205357640488583168L));
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT);
                }
                m(cnaVar, og1Var2, ul8.N(1365123137, new gx((fzi) uu5Var.k(x13.p), j2, z4, a8e.b(sr9Var, false, (gt5) objT), cnaVar), uu5Var), uu5Var, i9 | 384);
            } else {
                uu5Var.b0();
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final long j3 = j2;
                f0dVarW.d = new ut5(z, xadVar, z2, j3, f2, sr9Var, i2, i3) { // from class: hx
                    public final /* synthetic */ boolean t;
                    public final /* synthetic */ xad u;
                    public final /* synthetic */ boolean v;
                    public final /* synthetic */ long w;
                    public final /* synthetic */ float x;
                    public final /* synthetic */ sr9 y;
                    public final /* synthetic */ byte z;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.z = i3;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(49);
                        k2g.o(this.q, this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK, this.z);
                        return woi.a;
                    }
                };
            }
        }
        j2 = j;
        int i10 = i6 | i7;
        if (uu5Var.g(sr9Var)) {
            i4 = 1048576;
        } else {
            i4 = 524288;
        }
        i5 = i10 | i4;
        if ((533651 & i5) != 533650) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i5 & 1, z3)) {
            uu5Var.d0();
            if ((i2 & 1) == 0) {
                if ((i3 & 16) != 0) {
                    i5 &= -57345;
                    j2 = 9205357640488583168L;
                }
            } else if ((i3 & 16) != 0) {
                i5 &= -57345;
                j2 = 9205357640488583168L;
            }
            uu5Var.s();
            xad xadVar4 = xad.t;
            xadVar2 = xad.q;
            if (z) {
                k8e k8eVar3 = l7e.a;
                if (xadVar == xadVar2) {
                    z4 = false;
                } else {
                    z4 = false;
                }
            } else {
                k8e k8eVar4 = l7e.a;
                if (xadVar == xadVar2) {
                    z4 = true;
                } else {
                    z4 = true;
                }
            }
            if (z4) {
                og1Var = f81.b;
            } else {
                og1Var = f81.a;
            }
            og1 og1Var3 = og1Var;
            int i11 = i5 & 14;
            zH = (i11 == 4) | uu5Var.h(z4);
            objT = uu5Var.T();
            if (zH) {
                objT = new gt5() { // from class: fx
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        l8e l8eVar = (l8e) obj;
                        long jA = cnaVar.a();
                        l8eVar.b(l7e.a, new k7e(z ? y66.t : y66.u, jA, z4 ? j7e.q : j7e.u, (9223372034707292159L & jA) != 9205357640488583168L));
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            } else {
                objT = new gt5() { // from class: fx
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        l8e l8eVar = (l8e) obj;
                        long jA = cnaVar.a();
                        l8eVar.b(l7e.a, new k7e(z ? y66.t : y66.u, jA, z4 ? j7e.q : j7e.u, (9223372034707292159L & jA) != 9205357640488583168L));
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            }
            m(cnaVar, og1Var3, ul8.N(1365123137, new gx((fzi) uu5Var.k(x13.p), j2, z4, a8e.b(sr9Var, false, (gt5) objT), cnaVar), uu5Var), uu5Var, i11 | 384);
        } else {
            uu5Var.b0();
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final long j4 = j2;
            f0dVarW.d = new ut5(z, xadVar, z2, j4, f2, sr9Var, i2, i3) { // from class: hx
                public final /* synthetic */ boolean t;
                public final /* synthetic */ xad u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ long w;
                public final /* synthetic */ float x;
                public final /* synthetic */ sr9 y;
                public final /* synthetic */ byte z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.z = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(49);
                    k2g.o(this.q, this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK, this.z);
                    return woi.a;
                }
            };
        }
    }

    public static final void p(int i2, et5 et5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        int i3;
        uu5Var.k0(2111672474);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            k8e k8eVar = l7e.a;
            ayc.k(uu5Var, v7h.O(ttf.q(sr9Var, 25.0f, 25.0f), new lx(b2, et5Var, z)));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kx(et5Var, z, sr9Var, i2);
        }
    }

    public static final void q(lke lkeVar, fz1 fz1Var, d17 d17Var, uu5 uu5Var, int i2) {
        boolean z;
        e00 e00Var;
        pr9 pr9Var;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var2 = akd.w;
        e00 e00Var3 = akd.z;
        e00 e00Var4 = akd.x;
        e00 e00Var5 = akd.y;
        uu5Var2.k0(237807281);
        int i3 = i2 | (uu5Var2.g(lkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.g(d17Var) ? 256 : 128);
        boolean z3 = true;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            bo2 bo2VarA = zn2.a(new ee0(20.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var2);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z4 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var5, uu5Var2, bo2VarA);
            tl8.P(e00Var4, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var2, uu5Var2, sr9VarF0);
            xhd xhdVarA = uhd.a(new ee0(20.0f, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var5, uu5Var2, xhdVarA);
            tl8.P(e00Var4, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var2, uu5Var2, sr9VarF1);
            uu5Var2.i0(-1655966256);
            int i4 = 0;
            while (i4 < 5) {
                sr9 sr9VarF = d26.f(0.6666667f, new xj7(1.0f, z3), false);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                pr9 pr9Var3 = pr9Var2;
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var5, uu5Var2, wa9VarC);
                tl8.P(e00Var4, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var2, uu5Var2, sr9VarF2);
                if (i4 < ((k0) lkeVar.z).b()) {
                    uu5Var2.i0(171631829);
                    pr9Var = pr9Var3;
                    e00Var = e00Var5;
                    z2 = true;
                    ch2.g((rt6) ql2.N0(i4, fz1Var.g), ttf.d(pr9Var3, 1.0f), 16.0f, 0L, 0.0f, true, uu5Var2, 221616, 8);
                    uu5Var2.r(false);
                } else {
                    e00Var = e00Var5;
                    pr9Var = pr9Var3;
                    z2 = true;
                    uu5Var2.i0(171777901);
                    uu5Var2.r(false);
                }
                uu5Var2.r(z2);
                i4++;
                z3 = z2;
                e00Var3 = e00Var3;
                e00Var4 = e00Var4;
                pr9Var2 = pr9Var;
                e00Var5 = e00Var;
                za7Var = za7Var;
            }
            boolean z5 = z3;
            uu5Var2.r(false);
            uu5Var2.r(z5);
            String str = lkeVar.A;
            if (str == null) {
                uu5Var2.i0(-1538771125);
                uu5Var2.r(false);
                z = z5;
            } else {
                uu5Var2.i0(-1538771124);
                Set set = fke.a;
                z = z5;
                leg.I(str, null, fke.o(new t5h(d17Var.b, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var, 0, 1018);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(z);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(lkeVar, fz1Var, d17Var, i2, (byte) 18);
        }
    }

    public static final int r(LogRecord logRecord) {
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
    }

    public static final qs1 s(zs1 zs1Var, u97 u97Var) {
        return new qs1(zs1Var, u97Var);
    }

    public static vx5 t(vx5 vx5Var, cx cxVar) {
        return vx5Var.d(new c21(cxVar));
    }

    public static final float u(float f2) {
        return Math.max(I(f2, 1.6f, 0.07f, 0.19f), Math.max(I(f2, 4.3f, 0.07f, 0.19f), I(f2, 4.62f, 0.07f, 0.19f)));
    }

    public static final void v(float f2, int i2, int i3, hod hodVar) {
        float f3;
        int i4;
        hod hodVar2;
        hod hodVar3;
        hod hodVar4 = hodVar;
        hodVar4.r();
        mt0 mt0Var = hodVar4.a;
        byte b2 = 4;
        float fV = V(f2, 2, 4);
        hodVar4.s((0.005f * fV) + 1.0f, (fV * 0.011f) + 1.0f, 50.0f, 100.0f);
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        byte b3 = 11;
        float f4 = 16.0f;
        float f5 = 2.5f;
        switch (i2) {
            case 0:
                sy1.T(f2, i3, hodVar4);
                break;
            case 1:
                sy1.V(f2, i3, hodVar4);
                break;
            case 2:
                sy1.Y(f2, i3, hodVar4);
                break;
            case 3:
                sy1.d0(f2, i3, hodVar4);
                break;
            case 4:
                sy1.W(f2, i3, hodVar4);
                break;
            case 5:
                sy1.D(f2, i3, hodVar4);
                break;
            case 6:
                ry1.F(f2, i3, hodVar4);
                break;
            case 7:
                ry1.G(f2, i3, hodVar4);
                break;
            case 8:
                ry1.H(f2, i3, hodVar4);
                break;
            case 9:
                sy1.H(f2, i3, hodVar4);
                break;
            case 10:
                sy1.v(f2, i3, hodVar4);
                break;
            case 11:
                sy1.F(f2, i3, hodVar4);
                break;
            case 12:
                sy1.k0(f2, i3, hodVar4);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                jz1.c0(f2, i3, hodVar4);
                break;
            case 14:
                jz1.v(f2, i3, hodVar4);
                break;
            case 15:
                jz1.V(f2, i3, hodVar4);
                break;
            case 16:
                jz1.J(f2, i3, hodVar4);
                break;
            case 17:
                ry1.E(f2, i3, hodVar4);
                break;
            case 18:
                ry1.J(f2, i3, hodVar4);
                break;
            case 19:
                ry1.l(f2, i3, hodVar4);
                break;
            case 20:
                ry1.y(f2, i3, hodVar4);
                break;
            case 21:
                jz1.K(f2, i3, hodVar4);
                break;
            case 22:
                jz1.q(f2, i3, hodVar4);
                break;
            case 23:
                jz1.L(f2, i3, hodVar4);
                break;
            case 24:
                cz1.s0(f2, i3, hodVar4);
                break;
            case 25:
                cz1.X(f2, i3, hodVar4);
                break;
            case 26:
                cz1.e0(f2, i3, hodVar4);
                break;
            case 27:
                cz1.l0(f2, i3, hodVar4);
                break;
            case 28:
                yy1.z0(f2, i3, hodVar4);
                break;
            case 29:
                yy1.J0(f2, i3, hodVar4);
                break;
            case 30:
                yy1.w0(f2, i3, hodVar4);
                break;
            case 31:
                yy1.M(f2, i3, hodVar4);
                break;
            case 32:
                hz1.F(f2, i3, hodVar4);
                break;
            case 33:
                hz1.X(f2, i3, hodVar4);
                break;
            case 34:
                hz1.D(f2, i3, hodVar4);
                break;
            case 35:
                hz1.K(f2, i3, hodVar4);
                break;
            case 36:
                yy1.C0(f2, i3, hodVar4);
                break;
            case 37:
                yy1.I0(f2, i3, hodVar4);
                break;
            case 38:
                yy1.b0(f2, i3, hodVar4);
                break;
            case 39:
                yy1.m0(f2, i3, hodVar4);
                break;
            case 40:
                ez1.R(f2, i3, hodVar4);
                break;
            case 41:
                ez1.J(f2, i3, hodVar4);
                break;
            case 42:
                ez1.I(f2, i3, hodVar4);
                break;
            case 43:
                ez1.p(f2, i3, hodVar4);
                break;
            case 44:
                hz1.A0(f2, i3, hodVar4);
                break;
            case 45:
                hz1.J(f2, i3, hodVar4);
                break;
            case 46:
                hz1.U(f2, i3, hodVar4);
                break;
            case 47:
                hz1.R0(f2, i3, hodVar4);
                break;
            case 48:
                hz1.C(f2, i3, hodVar4);
                break;
            case 49:
                hz1.V(f2, i3, hodVar4);
                break;
            case 50:
                hz1.P(f2, i3, hodVar4);
                break;
            case 51:
                byte b4 = 20;
                byte b5 = 21;
                float fI = I(f2, 3.62f, 0.12f, 0.7f);
                hz1.O0(47.0f, -9550553, hodVar4);
                mt0 mt0Var2 = hodVar4.a;
                hod.i(hodVar4, -1, -15001824, 1.4f, null, new a22((byte) 9), 24);
                hod.i(hodVar, -9550553, -15001824, 1.6f, null, new a22((byte) 10), 24);
                hz1.M0(47.0f, mt0Var2.b, hodVar);
                hodVar.r();
                float fH = H(f2);
                float f6 = 2.3f;
                hodVar.n(b3.b(fH, 2.3f, 1.0f, fI * 3.5f), 50.0f, 73.0f);
                hodVar.y(fH * 0.9f * 1.0f, 0.8f * fI);
                float f7 = 1.0f;
                hz1.K0(hodVar, 47.0f, 0, 3.5f, true, 2);
                hod.g(hodVar, -14476519, 0.18f, null, new a22(b3), 4);
                int[] iArr = {-1, 1};
                int i5 = 0;
                while (i5 < 2) {
                    hod.i(hodVar, -14476519, -15001824, 1.4f, null, new ss(iArr[i5], (byte) 4), 24);
                    i5++;
                    f6 = f6;
                    f7 = f7;
                }
                float f8 = f7;
                float f9 = fI * 2.2f;
                hod.i(hodVar, -14476519, -15001824, 2.0f, null, new x12(f9, (byte) 19), 24);
                hod.x(hodVar, -10859960, 1.1f, 0.0f, null, new x12(f9, b4), 12);
                hz1.I0(hodVar, 47.0f, i3, f2, -14476519, (fI * 1.2f) + 1.6f, 96);
                hz1.L0(hodVar, 47.0f, 26.0f, i3, f2);
                hodVar.m();
                float fZ = f8 - ((z(S(f2, f6, 2.9f)) - R(f2, 3.5f, 3.74f)) * 0.86f);
                float f10 = fZ < 0.0f ? 0.0f : fZ;
                float f11 = 86.0f - (fI * 3.0f);
                hod.i(hodVar, -9550553, -15001824, 1.6f, null, new x12(hodVar, f11, b5), 24);
                float fS = S(f2, 3.62f, 4.2f);
                int i6 = 0;
                for (int i7 = 3; i6 < i7; i7 = 3) {
                    float f12 = i6;
                    float f13 = (4.5f * f12) + 77.5f;
                    float f14 = f10 * 26.0f;
                    hod.i(hodVar, -2695962, -15001824, 1.0f, hodVar.j(f13 - 1.2f, 0.0f, f13 + 1.2f, 0.0f, Float.valueOf(0.0f), -722948, Float.valueOf(f8), -6643022), new p30(f13, f11, f14, (byte) 18), 8);
                    float fT = zsk.t((fS * 1.5f) - (f12 * 0.18f), 0.0f, f8);
                    hodVar.t((f13 - 0.5f) - ((0.2f * f14) * fT), (f11 - 3.0f) - (f14 * fT), (hz1.B(fT) * 2.8f) + 1.2f, hz1.B(fT), -1);
                    i6++;
                }
                hodVar4 = hodVar;
                hz1.Z(hodVar4, 82.0f, f11, mt0Var2.b);
                break;
            case 52:
                hz1.H(f2, i3, hodVar4);
                break;
            case 53:
                hz1.C0(f2, i3, hodVar4);
                break;
            case 54:
                hz1.B0(f2, i3, hodVar4);
                break;
            case 55:
                hz1.A(f2, i3, hodVar4);
                break;
            case 56:
                float fI2 = I(f2, 3.0f, 0.6f, 1.5f);
                float fI3 = I(f2, 3.5f, 0.3f, 0.6f);
                hz1.O0(48.0f, -3623796, hodVar4);
                hod.i(hodVar4, -11629990, -15001824, 1.4f, null, new t22((byte) 28), 24);
                hod.x(hodVar, dbg.f0(0.5f, -11629990, -15001824), 1.0f, 0.0f, null, new z22((byte) 8), 12);
                hod.i(hodVar, -11629990, -15001824, 1.2f, null, new z22((byte) 9), 24);
                hod.x(hodVar, dbg.f0(0.45f, -3623796, -15001824), 1.4f, 0.0f, null, new z22((byte) 10), 12);
                hz1.M0(48.0f, mt0Var.b, hodVar);
                hodVar.r();
                float fH2 = H(f2);
                hodVar.n(b3.b(fH2, 2.3f, 1.0f, 0.0f), 50.0f, 74.0f);
                hodVar.y(fH2 * 0.9f * 1.0f, fI3 * 1.8f);
                hz1.K0(hodVar, 48.0f, 0, 1.5f, false, 10);
                hod.g(hodVar, -9811406, 0.0f, null, new z22(b3), 6);
                hod.g(hodVar, mt0Var.b, 0.0f, null, new z22((byte) 12), 6);
                hz1.I0(hodVar, 48.0f, i3, f2, -11914204, 1.0f, 96);
                final float[] fArr = {33.5f, 46.0f, 47.0f, 46.0f, 46.4f, 55.4f, 34.2f, 55.4f};
                final float[] fArr2 = {53.0f, 46.0f, 66.5f, 46.0f, 65.8f, 55.4f, 53.6f, 55.4f};
                final byte b6 = 0;
                hod.g(hodVar, dbg.f0(fI2, -1, -10958608), (fI2 * 0.3f) + 0.14f, null, new gt5() { // from class: a32
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        byte b7 = b6;
                        woi woiVar = woi.a;
                        float[] fArr3 = fArr2;
                        float[] fArr4 = fArr;
                        god godVar = (god) obj;
                        switch (b7) {
                            case 0:
                                godVar.getClass();
                                ez1.S(godVar, fArr4);
                                ez1.S(godVar, fArr3);
                                break;
                            default:
                                godVar.getClass();
                                ez1.S(godVar, fArr4);
                                ez1.S(godVar, fArr3);
                                godVar.e(47.0f, 49.6f);
                                godVar.h(50.0f, 48.0f, 53.0f, 49.6f);
                                godVar.e(33.5f, 49.0f);
                                godVar.d(25.5f, 47.5f);
                                godVar.e(66.5f, 49.0f);
                                godVar.d(74.5f, 47.5f);
                                break;
                        }
                        return woiVar;
                    }
                }, 4);
                final byte b7 = 1;
                hod.x(hodVar, -14015456, 1.5f, 0.0f, null, new gt5() { // from class: a32
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        byte b8 = b7;
                        woi woiVar = woi.a;
                        float[] fArr3 = fArr2;
                        float[] fArr4 = fArr;
                        god godVar = (god) obj;
                        switch (b8) {
                            case 0:
                                godVar.getClass();
                                ez1.S(godVar, fArr4);
                                ez1.S(godVar, fArr3);
                                break;
                            default:
                                godVar.getClass();
                                ez1.S(godVar, fArr4);
                                ez1.S(godVar, fArr3);
                                godVar.e(47.0f, 49.6f);
                                godVar.h(50.0f, 48.0f, 53.0f, 49.6f);
                                godVar.e(33.5f, 49.0f);
                                godVar.d(25.5f, 47.5f);
                                godVar.e(66.5f, 49.0f);
                                godVar.d(74.5f, 47.5f);
                                break;
                        }
                        return woiVar;
                    }
                }, 12);
                float fB = B(f2, 0.2f, 1);
                hod.x(hodVar, -1, 1.1f, ez1.l(fB) * 0.7f, null, new x22(fB, (byte) 5), 8);
                hod.i(hodVar, -14803420, -15001824, 2.0f, null, new z22((byte) 14), 24);
                hod.x(hodVar, -11908520, 1.2f, 0.9f, null, new t22((byte) 29), 8);
                hod.x(hodVar, -12829622, 3.0f, 0.0f, null, new z22((byte) 0), 12);
                hod hodVar5 = hodVar;
                hod.i(hodVar5, -14803420, -15001824, 2.0f, null, new z22((byte) 1), 24);
                byte b8 = 2;
                hod.x(hodVar5, -11908520, 1.0f, 0.8f, null, new z22(b8), 8);
                hz1.L0(hodVar5, 48.0f, 26.0f, i3, f2);
                hodVar5.m();
                float fV2 = (V(f2, 9, 4) * 2.0f * fI2) + (V(f2, 2, 4) * 2.5f);
                int i8 = 0;
                while (i8 < 5) {
                    float f15 = i8;
                    float fB2 = B(f2, f15 / 5.0f, b8);
                    float fSin = 78.0f + (((fB2 * 3.0f) + 2.0f) * ((float) Math.sin((6.2831855f * fB2) + f15)));
                    float f16 = 62.0f - (((fI2 * 20.0f) + 16.0f) * fB2);
                    float f17 = (fB2 * 3.4f) + 2.0f + (fI2 * 1.6f);
                    float fD = lra.D(fI2, 0.6f, 0.22f, ez1.l(fB2));
                    ht0 ht0VarH = hodVar5.h(fSin, f16, f17, 1.0f, dbg.f0(0.4f, -10958608, -1));
                    hodVar5 = hodVar;
                    hodVar5.d(fSin, f16, f17, f17, -10958608, fD, ht0VarH);
                    i8++;
                    b8 = 2;
                }
                hodVar5.r();
                hodVar5.n(fV2, 79.0f, 86.0f);
                hodVar.d(79.0f, 77.0f, 14.0f, 14.0f, -10958608, (fI2 * 0.45f) + 0.25f, hodVar5.h(79.0f, 77.0f, 14.0f, 1.0f, -10958608));
                hod.i(hodVar, -1050886, -15001824, 1.5f, null, new z22((byte) 4), 16);
                hod.g(hodVar, -10958608, 0.0f, hodVar.j(79.0f, 73.0f, 79.0f, 85.0f, fValueOf, Integer.valueOf(dbg.f0(0.35f, -10958608, -1)), fValueOf2, Integer.valueOf(dbg.f0(0.45f, -10958608, -14796150))), new x22((U(f2, 0.25f, 9) * 1.4f * fI2) + (U(f2, 0.25f, 2) * 1.2f), (byte) 4), 2);
                for (int i9 = 0; i9 < 3; i9++) {
                    float f18 = i9;
                    float fB3 = B(f2, f18 / 3.0f, 3);
                    hod.b(hodVar, (f18 * 3.4f) + 75.5f, 82.5f - (6.5f * fB3), (fI2 * 0.5f) + 0.7f, -1, ez1.l(fB3) * 0.9f, null, 32);
                }
                hod.x(hodVar, -1, 1.0f, 0.75f, null, new z22((byte) 5), 8);
                hodVar4 = hodVar;
                hod.x(hodVar4, -15001824, 1.6f, 0.0f, null, new z22((byte) 6), 12);
                hodVar4.m();
                hod.i(hodVar4, -3623796, -15001824, 1.6f, null, new z22(hodVar4, (byte) 7), 24);
                hz1.Z(hodVar4, 79.0f, 91.0f, -1456068);
                break;
            case 57:
                byte b9 = 8;
                float fZ2 = z(I(f2, 3.2f, 0.55f, 1.3f));
                float fV3 = V(f2, 1, 4) * 1.1f;
                hod.i(hodVar, -15264742, -15001824, 2.0f, null, new z22((byte) 15), 24);
                hz1.N0(47.0f, -15000798, -15724522, hodVar);
                hz1.M0(47.0f, mt0Var.b, hodVar);
                hod.i(hodVar, -724502, -15001824, 1.5f, null, new z22((byte) 20), 24);
                hodVar.r();
                float fH3 = H(f2);
                hodVar.n(b3.b(fH3, 2.3f, 1.0f, (-3.0f) * fZ2), 50.0f, 73.0f);
                hodVar.y(fH3 * 0.9f * 1.0f, 0.0f);
                hz1.K0(hodVar, 47.0f, 0, -1.5f, false, 2);
                hod.i(hodVar, -15264742, -15001824, 2.0f, null, new z22((byte) 21), 24);
                hod.i(hodVar, -15264742, -15001824, 1.6f, null, new z22((byte) 22), 24);
                hod.x(hodVar, -11910062, 1.1f, 0.9f, null, new z22((byte) 23), 8);
                hz1.I0(hodVar, 47.0f, i3, f2, -15264742, 0.5f, 64);
                float fH4 = H(f2);
                if (i3 == 0) {
                    hod.x(hodVar, -15001824, 1.5f, 0.0f, null, new x22(fH4, (byte) 6), 12);
                    f3 = f2;
                    i4 = i3;
                } else {
                    u6e.d0((fH4 * 0.6f) + 50.0f, 62.0f, 3.4f, f2, i3, -15001824, hodVar);
                    f3 = f2;
                    i4 = i3;
                }
                if (i4 == 1 || i4 == 9) {
                    hodVar2 = hodVar;
                } else {
                    hodVar2 = hodVar;
                    hod.x(hodVar2, -15001824, 1.1f, 0.0f, null, new z22((byte) 24), 12);
                }
                hz1.L0(hodVar2, 47.0f, 26.0f, i4, f3);
                hodVar2.m();
                int[] iArr2 = {-1, 1};
                for (int i10 = 0; i10 < 2; i10++) {
                    int i11 = iArr2[i10];
                    float f19 = (i11 * 25.0f) + 50.0f;
                    hod.i(hodVar2, -15264742, -15001824, 1.5f, null, new z02(f19, i11, fV3, (byte) 7), 24);
                    hodVar2 = hodVar;
                    hod.x(hodVar2, -11910062, 0.9f, 0.9f, null, new z02(f19, i11, fV3, b9), 8);
                }
                hodVar2.r();
                hodVar2.y(0.0f, (-6.0f) * fZ2);
                hodVar2.n((V(f3, 7, 4) * 16.0f * fZ2) + (180.0f * fZ2), 73.0f, 74.0f);
                int i12 = 0;
                for (int i13 = 4; i12 < i13; i13 = 4) {
                    float f20 = i12;
                    float f21 = (f20 * 2.8f) + 68.8f;
                    float fMax = (fZ2 * 1.2f) + ((((i12 == 1 || i12 == 2) ? 0.9f : 0.0f) + 5.2f) - (((1.0f - fZ2) * Math.max(0.0f, U(f3, f20 * 0.22f, 5))) * 1.6f));
                    hod.x(hodVar2, -15001824, 3.5f, 0.0f, null, new z02(f21, i12, fMax, (byte) 9), 12);
                    hodVar2 = hodVar;
                    hod.x(hodVar2, -1384494, 2.1f, 0.0f, null, new z02(f21, i12, fMax, (byte) 6), 12);
                    i12++;
                }
                hod.x(hodVar, -15001824, 3.5f, 0.0f, null, new z22((byte) 16), 12);
                hodVar4 = hodVar;
                hod.x(hodVar4, -1384494, 2.1f, 0.0f, null, new z22((byte) 17), 12);
                hod.i(hodVar4, -1384494, -15001824, 1.5f, null, new z22(hodVar4, (byte) 18), 24);
                hod.x(hodVar4, dbg.f0(0.6f, -1384494, -15001824), 0.9f, 0.0f, null, new z22((byte) 19), 12);
                hodVar4.m();
                break;
            case 58:
                byte b10 = 10;
                Float fValueOf3 = Float.valueOf(0.5f);
                float fZ3 = z(S(f2, 2.4f, 3.2f));
                float fZ4 = z(S(f2, 4.3f, 5.1f));
                float f22 = fZ3 - fZ4;
                float fI4 = I(f2, 3.4f, 1.1f, 1.2f);
                hod.i(hodVar, -4678540, -15001824, 2.0f, hodVar.j(50.0f, 76.0f, 50.0f, 108.0f, fValueOf, -4678540, fValueOf2, Integer.valueOf(dbg.f0(0.3f, -4678540, -14018744))), new t22((byte) 15), 8);
                hod hodVar6 = hodVar;
                hod.x(hodVar6, dbg.f0(0.4f, -4678540, -15001824), 1.1f, 0.0f, null, new z22((byte) 13), 12);
                float fV4 = V(f2, 1, 4) * 1.2f;
                hodVar6.r();
                float fH5 = H(f2);
                hodVar6.n(b3.b(fH5, 2.3f, 1.0f, fV4), 50.0f, 75.0f);
                hodVar6.y(fH5 * 0.9f * 1.0f, (-0.8f) * fI4);
                float fH6 = H(f2);
                hodVar6.s(1.13f, 1.13f, 50.0f, 67.0f);
                int i14 = 1;
                int[] iArr3 = {-1, 1};
                int i15 = 0;
                while (i15 < 2) {
                    int i16 = iArr3[i15];
                    hodVar6.r();
                    float f23 = i16;
                    hodVar6.n(cg5.a(fI4, f4, b3.c(f2, i16 == i14 ? 0.2f : 0.0f, f5, 6.0f, 2), f23), (f23 * 20.0f) + 50.0f, 50.0f);
                    hod.i(hodVar6, -5847926, -15001824, 1.9f, null, new ss(i16, b10), 24);
                    hodVar6 = hodVar;
                    hod.g(hodVar6, -1463904, 0.9f, null, new ss(i16, b3), 4);
                    hodVar6.m();
                    i15++;
                    f4 = f4;
                    i14 = 1;
                    f5 = 2.5f;
                }
                hod.i(hodVar6, -5847926, -15001824, 2.0f, hodVar6.l(43.0f, 41.0f, 40.0f, fValueOf, Integer.valueOf(dbg.f0(0.3f, -5847926, -1)), fValueOf3, -5847926, fValueOf2, Integer.valueOf(dbg.f0(0.28f, -5847926, -14018744))), new z22((byte) 25), 8);
                hod.x(hodVar, -723734, 0.8f, 0.85f, null, new z22((byte) 26), 8);
                hod.x(hodVar, dbg.f0(0.4f, -5847926, -15001824), 0.9f, 0.8f, null, new z22((byte) 27), 8);
                u6e.A(59.4f, 15.0f, 2.8f, f2, i3, hodVar);
                u6e.Y(hodVar, 50.6f, 11.8f, 6.3f, i3, f2, fH6, -14412257);
                hod.x(hodVar, dbg.f0(0.55f, -5847926, -15001824), 1.0f, 0.0f, null, new t22((byte) 16), 12);
                u6e.d0(50.0f, 62.0f, 2.7f, f2, i3, -15001824, hodVar);
                u6e.c0(hodVar, 51.0f, 25.0f, i3, f2);
                hodVar.m();
                hod.i(hodVar, dbg.f0(0.3f, -4678540, -1), -15001824, 1.8f, null, new t22((byte) 17), 24);
                float fB4 = b3.b((float) Math.sin(L(f2, 3, 4)), 3.0f, f22, 22.0f);
                float fV5 = (84.0f - (f22 * 50.0f)) + (V(f2, 4, 4) * 1.2f * f22);
                hodVar.d(fB4, fV5, 12.0f, 12.0f, -4200193, f22 * 0.75f, hodVar.h(fB4, fV5, 12.0f, 1.0f, -4200193));
                hodVar.r();
                hodVar.n((V(f2, 3, 4) * 40.0f * f22) + ((fZ3 + fZ4) * 360.0f), fB4, fV5);
                hod.i(hodVar, -4669236, -15001824, 1.5f, hodVar.l(fB4 - 1.6f, fV5 - 1.8f, 6.4f, fValueOf, -1, fValueOf3, -4669236, fValueOf2, -9801088), new r22(fB4, fV5, (byte) 3), 8);
                hod.x(hodVar, -10853776, 0.8f, 0.0f, null, new r22(fB4, fV5, (byte) 7), 12);
                hodVar.m();
                for (int i17 = 0; i17 < 4; i17++) {
                    float fK = K(f2, i17 / 4.0f, 2);
                    double d2 = fK;
                    hodVar.t((((float) Math.cos(d2)) * 9.0f) + fB4, (((float) Math.sin(d2)) * 9.0f) + fV5, 1.6f, zsk.t((((float) Math.sin(fK * 2.0f)) * 0.5f) + 0.5f, 0.0f, 1.0f) * f22, -1);
                }
                hodVar4 = hodVar;
                hodVar4.r();
                hodVar4.y(6.0f, 2.0f - (8.0f * fI4));
                hodVar4.n((-18.0f) * fI4, 66.0f, 90.0f);
                hod.i(hodVar4, -4678540, -15001824, 1.6f, null, new t22(hodVar4), 24);
                hod.i(hodVar4, -5847926, -15001824, 1.4f, null, new z22(hodVar4, (byte) 3), 24);
                hodVar.m();
                break;
            default:
                float fI5 = I(f2, 3.1f, 0.3f, 1.0f);
                float fV6 = V(f2, 1, 4) * 2.0f;
                float fU = U(f2, 0.22f, 1) * 2.4f;
                hod.i(hodVar4, -1186088, -15001824, 2.0f, null, new r22(fV6, fU, b2), 24);
                hod.x(hodVar, -7700366, 1.1f, 0.7f, null, new r22(fV6, fU, (byte) 10), 8);
                hz1.O0(45.0f, -12952426, hodVar);
                hz1.M0(45.0f, mt0Var.b, hodVar);
                hod.i(hodVar, mt0Var.b, -15001824, 1.4f, null, new t22((byte) 19), 24);
                hod.x(hodVar, -15001824, 3.4f, 0.0f, null, new t22((byte) 20), 12);
                hod.x(hodVar, -2564376, 2.0f, 0.0f, null, new t22((byte) 21), 12);
                hod.i(hodVar, -2564376, -15001824, 1.0f, null, new t22((byte) 23), 24);
                hodVar.r();
                float fH7 = H(f2);
                hodVar.n(b3.b(fH7, 2.3f, 1.0f, (-2.5f) * fI5), 50.0f, 71.0f);
                hodVar.y(fH7 * 0.9f * 1.0f, 0.0f);
                hz1.K0(hodVar, 45.0f, 0, -1.5f, false, 2);
                hod.i(hodVar, -1186088, -15001824, 2.0f, null, new t22((byte) 24), 24);
                hod.x(hodVar, -7700366, 1.0f, 0.8f, null, new t22((byte) 25), 8);
                hod.i(hodVar, dbg.f0(0.22f, -1186088, -7700366), -7700366, 1.1f, null, new t22((byte) 26), 24);
                byte b11 = 18;
                hz1.I0(hodVar, 45.0f, i3, f2, -6649238, 0.2f, 96);
                if (i3 == 1 || i3 == 9) {
                    hodVar3 = hodVar;
                } else {
                    hodVar3 = hodVar;
                    hod.x(hodVar3, -15001824, 1.1f, 0.0f, null, new t22((byte) 27), 12);
                }
                hz1.L0(hodVar3, 45.0f, 26.0f, i3, f2);
                hodVar3.m();
                float fA = cg5.a(fI5, 0.6f, 1.0f, V(f2, 3, 4));
                hod.i(hodVar3, dbg.f0(0.3f, -7592908, -15001824), -15001824, 1.3f, null, new l22(fA, (byte) 29), 24);
                hod.x(hodVar, -15001824, 3.6f, 0.0f, null, new x22(f2, (byte) 0), 12);
                hod.x(hodVar, -13948108, 2.2f, 0.0f, null, new x22(f2, (byte) 1), 12);
                hod.i(hodVar, -13948108, -15001824, 1.6f, null, new t22(b11), 24);
                float f24 = fI5 * 3.0f;
                float f25 = 85.5f + (f24 * 0.2f);
                float fC = b3.c(f2, 0.3f, 0.7f, 65.0f - (f24 * 1.5f), 2);
                hod.x(hodVar, -15001824, 5.6f, 0.0f, null, new r22(f25, fC, (byte) 5), 12);
                hod.x(hodVar, -13948108, 4.0f, 0.0f, null, new r22(f25, fC, (byte) 6), 12);
                float f26 = (-38.0f) - (fI5 * 36.0f);
                double d3 = (3.1415927f * f26) / 180.0f;
                float fCos = (float) Math.cos(d3);
                float fSin2 = (float) Math.sin(d3);
                float fV7 = ((V(f2, 13, 4) * 2.5f) + 17.0f) * fI5;
                float f27 = (fCos * 5.4f) + f25;
                float f28 = (5.4f * fSin2) + fC;
                float fB5 = b3.b(fCos, fV7, 0.5f, f27);
                float fB6 = b3.b(fSin2, fV7, 0.5f, f28);
                float f29 = (fI5 * 9.0f) + 3.0f;
                hodVar.d(fB5, fB6, f29, f29, -20422, fI5 * 0.7f, hodVar.h(fB5, fB6, f29, 1.0f, -20422));
                float f30 = fI5 * 1.6f;
                float f31 = 0.1f + fV7;
                hodVar.f(-34278, f30 > 1.0f ? 1.0f : f30, hodVar.j(f27, f28, (fCos * f31) + f27, (f31 * fSin2) + f28, fValueOf, -2368, Float.valueOf(0.45f), -24544, fValueOf2, Integer.valueOf(dbg.B(-1559014, 0.0f))), new jt0(fI5, f27, f28, fCos, fV7, fSin2, (byte) 1));
                hodVar.r();
                hodVar.n(f26, f25, fC);
                hod.i(hodVar, -2501950, -15001824, 1.0f, null, new r22(f25, fC, (byte) 8), 24);
                hod.i(hodVar, -13948108, -15001824, 1.5f, null, new r22(f25, fC, (byte) 9), 24);
                y22 y22Var = new y22(f25, fC, fI5, (byte) 0);
                hodVar4 = hodVar;
                hod.i(hodVar4, -13948108, -15001824, 1.3f, null, y22Var, 24);
                hod.b(hodVar4, f25 + 0.4f, fC - 1.4f, 1.0f, -11716, 0.0f, null, 48);
                hodVar.m();
                hod.i(hodVar4, -7592908, -15001824, 1.4f, null, new x22(fA, (byte) 2), 24);
                hod.x(hodVar4, dbg.f0(0.5f, -7592908, -15001824), 0.9f, 0.0f, null, new x22(fA, (byte) 3), 12);
                break;
        }
        hodVar4.m();
    }

    public static final vx5 w(vx5 vx5Var, mc mcVar) {
        return vx5Var.d(new le(mcVar));
    }

    public static final Object x(j2g j2gVar, int i2) {
        Object obj;
        j2gVar.getClass();
        int iC = qt.c(j2gVar.u, i2, j2gVar.q);
        if (iC < 0 || (obj = j2gVar.t[iC]) == a) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public static final rt6 y(ku1 ku1Var, float f2) {
        int iCeil = ((int) Math.ceil(f2)) << 1;
        hv hvVarA = as4.c;
        fs fsVarA = as4.d;
        oy1 oy1Var = as4.e;
        if (hvVarA == null || fsVarA == null) {
            hvVarA = dtk.a(iCeil, iCeil, 1, 24);
            as4.c = hvVarA;
            fsVarA = gs.a(hvVarA);
            as4.d = fsVarA;
        } else {
            Bitmap bitmap = hvVarA.a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                hvVarA = dtk.a(iCeil, iCeil, 1, 24);
                as4.c = hvVarA;
                fsVarA = gs.a(hvVarA);
                as4.d = fsVarA;
            }
        }
        hv hvVar = hvVarA;
        fs fsVar = fsVarA;
        if (oy1Var == null) {
            oy1Var = new oy1();
            as4.e = oy1Var;
        }
        oy1 oy1Var2 = oy1Var;
        ny1 ny1Var = oy1Var2.q;
        eh7 layoutDirection = ku1Var.q.getLayoutDirection();
        Bitmap bitmap2 = hvVar.a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        w04 w04Var = ny1Var.a;
        eh7 eh7Var = ny1Var.b;
        my1 my1Var = ny1Var.c;
        long j = ny1Var.d;
        ny1Var.a = ku1Var;
        ny1Var.b = layoutDirection;
        ny1Var.c = fsVar;
        ny1Var.d = jFloatToRawIntBits;
        fsVar.j();
        ph4.H0(oy1Var2, -72057594037927936L, 0L, oy1Var2.i(), 0.0f, null, 0, 58);
        ph4.H0(oy1Var2, -72057594037927936L, 0L, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, null, 0, 120);
        ph4.X0(oy1Var2, -72057594037927936L, f2, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, null, 0, 120);
        fsVar.q();
        ny1Var.a = w04Var;
        ny1Var.b = eh7Var;
        ny1Var.c = my1Var;
        ny1Var.d = j;
        return hvVar;
    }

    public static final float z(float f2) {
        float fT = zsk.t(f2, 0.0f, 1.0f);
        return cg5.a(fT, 2.0f, 3.0f, fT * fT);
    }
}
