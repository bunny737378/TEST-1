package com.cinopsys.movieshows.feature.widget;

import android.content.Context;
import defpackage.hc0;
import defpackage.ja3;
import defpackage.jd;
import defpackage.ne;
import defpackage.px5;
import defpackage.sqh;
import defpackage.v2a;
import defpackage.woi;
import defpackage.y7k;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class RevealEpisodeAction implements jd {
    public static final ne a = new ne("episode");

    @Override // defpackage.jd
    public final Object a(Context context, hc0 hc0Var, v2a v2aVar, ja3 ja3Var) {
        Object objPutIfAbsent;
        new px5(context);
        int i = hc0Var.a;
        ConcurrentHashMap concurrentHashMap = y7k.a;
        String str = (String) v2aVar.a.get(a);
        woi woiVar = woi.a;
        if (str == null) {
            return woiVar;
        }
        ConcurrentHashMap concurrentHashMap2 = y7k.a;
        Integer numValueOf = Integer.valueOf(i);
        Object objNewKeySet = concurrentHashMap2.get(numValueOf);
        if (objNewKeySet == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(numValueOf, (objNewKeySet = ConcurrentHashMap.newKeySet()))) != null) {
            objNewKeySet = objPutIfAbsent;
        }
        ((Set) objNewKeySet).add(str);
        sqh.G(context, i);
        return woiVar;
    }
}
