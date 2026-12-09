package com.cinopsys.movieshows.feature.widget;

import android.content.Context;
import defpackage.b3;
import defpackage.gck;
import defpackage.gu3;
import defpackage.hc0;
import defpackage.ick;
import defpackage.ja3;
import defpackage.jd;
import defpackage.ln3;
import defpackage.lpa;
import defpackage.m7k;
import defpackage.mpa;
import defpackage.ne;
import defpackage.t8k;
import defpackage.v2a;
import defpackage.woi;
import defpackage.y05;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class MarkWatchedAction implements jd {
    public static final ne a = new ne("movie");
    public static final ne b = new ne("show");
    public static final ne c = new ne("season");
    public static final ne d = new ne("episode");

    @Override // defpackage.jd
    public final Object a(Context context, hc0 hc0Var, v2a v2aVar, ja3 ja3Var) {
        Integer num;
        LinkedHashMap linkedHashMap = v2aVar.a;
        String str = (String) linkedHashMap.get(a);
        y05 y05Var = y05.t;
        woi woiVar = woi.a;
        if (str != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("action", "mark_movie_watched");
            linkedHashMap2.put("movie_backend_id", str);
            ln3 ln3Var = new ln3(linkedHashMap2);
            ick.C0(ln3Var);
            String strConcat = "movie_".concat(str);
            mpa mpaVar = (mpa) ((lpa) ((lpa) new lpa(WidgetMarkWatchedWorker.class).h(ln3Var)).f()).b();
            gck gckVarE = gck.e(context);
            gckVarE.getClass();
            gckVarE.d("widget_mark_watched_".concat(strConcat), y05Var, mpaVar);
            return woiVar;
        }
        String str2 = (String) linkedHashMap.get(b);
        if (str2 != null && (num = (Integer) linkedHashMap.get(c)) != null) {
            int iIntValue = num.intValue();
            Integer num2 = (Integer) linkedHashMap.get(d);
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                ConcurrentHashMap concurrentHashMap = m7k.a;
                gu3 gu3Var = gu3.a;
                concurrentHashMap.put(str2, Long.valueOf(gu3.w()));
                t8k.c(context);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("action", "mark_episode_watched");
                linkedHashMap3.put("show_backend_id", str2);
                linkedHashMap3.put("season_number", num);
                linkedHashMap3.put("episode_number", num2);
                ln3 ln3Var2 = new ln3(linkedHashMap3);
                ick.C0(ln3Var2);
                StringBuilder sbN = b3.n("episode_", iIntValue, str2, "_", "_");
                sbN.append(iIntValue2);
                String string = sbN.toString();
                mpa mpaVar2 = (mpa) ((lpa) ((lpa) new lpa(WidgetMarkWatchedWorker.class).h(ln3Var2)).f()).b();
                gck gckVarE2 = gck.e(context);
                gckVarE2.getClass();
                gckVarE2.d("widget_mark_watched_".concat(string), y05Var, mpaVar2);
            }
        }
        return woiVar;
    }
}
