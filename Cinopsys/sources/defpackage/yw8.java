package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yw8 {
    public int a;
    public int b;

    public final Long a() {
        if (this.a < 78) {
            return null;
        }
        this.a = 0;
        int i = this.b + 1;
        this.b = i;
        long j = ((long) i) * 10000;
        if (j > 60000) {
            j = 60000;
        }
        return Long.valueOf(j);
    }

    public final void b(int i) {
        this.a += i;
    }
}
