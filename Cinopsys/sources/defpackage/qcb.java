package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qcb {
    public static final pcb Companion = new pcb();
    public static final zj7[] g;
    public final String a;
    public final String b;
    public final List c;
    public final List d;
    public final Map e;
    public final Long f;

    static {
        n9a n9aVar = new n9a((byte) 8);
        ip7 ip7Var = ip7.t;
        g = new zj7[]{null, null, e77.H(ip7Var, n9aVar), e77.H(ip7Var, new n9a((byte) 9)), e77.H(ip7Var, new n9a((byte) 10)), null};
    }

    public /* synthetic */ qcb(int i, String str, String str2, List list, List list2, Map map, Long l) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, ocb.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        int i2 = i & 4;
        mp4 mp4Var = mp4.q;
        if (i2 == 0) {
            this.c = mp4Var;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = mp4Var;
        } else {
            this.d = list2;
        }
        if ((i & 16) == 0) {
            this.e = np4.q;
        } else {
            this.e = map;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qcb)) {
            return false;
        }
        qcb qcbVar = (qcb) obj;
        return e77.i(this.a, qcbVar.a) && e77.i(this.b, qcbVar.b) && e77.i(this.c, qcbVar.c) && e77.i(this.d, qcbVar.d) && e77.i(this.e, qcbVar.e) && e77.i(this.f, qcbVar.f);
    }

    public final int hashCode() {
        int iF = bvc.f(bjb.f(bjb.f(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        Long l = this.f;
        return iF + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "PersistedRemoteConfigurationState(domain=" + this.a + ", manifest=" + this.b + ", activeTopics=" + this.c + ", prefetchBlobs=" + this.d + ", topics=" + this.e + ", lastRefreshTime=" + this.f + ')';
    }

    public qcb(String str, String str2, List list, List list2, Map map, Long l) {
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = list2;
        this.e = map;
        this.f = l;
    }
}
