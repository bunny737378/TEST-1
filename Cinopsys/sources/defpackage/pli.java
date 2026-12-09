package defpackage;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pli implements Serializable {
    public static final pli u;
    public static final LinkedHashMap v;
    public final String q;
    public final short t;

    static {
        pli pliVar = new pli("http", 80);
        u = pliVar;
        List listO = bn1.O(pliVar, new pli("https", 443), new pli("ws", 80), new pli("wss", 443), new pli("socks", 1080));
        int iQ = kk8.Q(rl2.t0(listO, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : listO) {
            linkedHashMap.put(((pli) obj).q, obj);
        }
        v = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pli(String str, int i) {
        this.q = str;
        this.t = i;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.toLowerCase(cCharAt) != cCharAt) {
                ds.i("All characters should be lower case");
                throw null;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pli)) {
            return false;
        }
        pli pliVar = (pli) obj;
        return this.q.equals(pliVar.q) && this.t == pliVar.t;
    }

    public final int hashCode() {
        return Integer.hashCode(this.t) + (this.q.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("URLProtocol(name=");
        sb.append(this.q);
        sb.append(", defaultPort=");
        return cg5.o(sb, this.t, ')');
    }
}
