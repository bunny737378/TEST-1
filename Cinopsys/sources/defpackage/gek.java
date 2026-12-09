package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gek {
    public static final fek Companion = new fek();
    public final String a;
    public final String b;

    public /* synthetic */ gek(int i, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, eek.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gek)) {
            return false;
        }
        gek gekVar = (gek) obj;
        return e77.i(this.a, gekVar.a) && e77.i(this.b, gekVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkflowMetadata(workflowId=");
        sb.append(this.a);
        sb.append(", stepId=");
        return tb2.p(sb, this.b, ')');
    }

    public gek(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }
}
