package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pek {
    public static final oek Companion = new oek();
    public final String a;
    public final efk b;
    public final String c;
    public final String d;

    public /* synthetic */ pek(int i, String str, efk efkVar, String str2, String str3) {
        if (15 != (i & 15)) {
            n7b.c0(i, 15, nek.a.e());
            throw null;
        }
        this.a = str;
        this.b = efkVar;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pek)) {
            return false;
        }
        pek pekVar = (pek) obj;
        return e77.i(this.a, pekVar.a) && this.b == pekVar.b && e77.i(this.c, pekVar.c) && e77.i(this.d, pekVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkflowTrigger(name=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", actionId=");
        sb.append(this.c);
        sb.append(", componentId=");
        return tb2.p(sb, this.d, ')');
    }
}
