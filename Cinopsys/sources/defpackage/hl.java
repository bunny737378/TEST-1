package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hl {
    public final /* synthetic */ byte a = 0;
    public final boolean b;
    public final String c;

    public hl(String str, boolean z) {
        this.c = str;
        this.b = z;
    }

    public final String a() {
        return this.c;
    }

    public final boolean b() {
        return this.b;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                String str = this.c;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                sb.append(this.b);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public hl(boolean z, String str) {
        this.b = z;
        this.c = str;
    }
}
