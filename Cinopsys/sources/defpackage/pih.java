package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pih {
    public static final Map a;
    public static final LinkedHashMap b;

    static {
        Map mapS = jk8.S(new k3b(28, "Action"), new k3b(12, "Adventure"), new k3b(16, "Animation"), new k3b(35, "Comedy"), new k3b(80, "Crime"), new k3b(99, "Documentary"), new k3b(18, "Drama"), new k3b(10751, "Family"), new k3b(14, "Fantasy"), new k3b(36, "History"), new k3b(27, "Horror"), new k3b(10402, "Music"), new k3b(9648, "Mystery"), new k3b(10749, "Romance"), new k3b(878, "Science Fiction"), new k3b(10770, "TV Movie"), new k3b(53, "Thriller"), new k3b(10752, "War"), new k3b(37, "Western"), new k3b(10759, "Action & Adventure"), new k3b(10762, "Kids"), new k3b(10763, "News"), new k3b(10764, "Reality"), new k3b(10765, "Sci-Fi & Fantasy"), new k3b(10766, "Soap"), new k3b(10767, "Talk"), new k3b(10768, "War & Politics"));
        a = mapS;
        Set<Map.Entry> setEntrySet = mapS.entrySet();
        int iQ = kk8.Q(rl2.t0(setEntrySet, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Map.Entry entry : setEntrySet) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            String lowerCase = xcg.y1((String) entry.getValue()).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            linkedHashMap.put(lowerCase, Integer.valueOf(iIntValue));
        }
        b = linkedHashMap;
    }
}
