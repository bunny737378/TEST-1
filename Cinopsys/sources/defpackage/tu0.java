package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tu0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final long e;

    public tu0(b6a b6aVar) {
        b6aVar.getClass();
        float f = b6aVar.c;
        float f2 = b6aVar.d;
        float f3 = b6aVar.b;
        int i = b6aVar.a;
        long j = b6aVar.e;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = j;
    }

    public final String toString() {
        return "BackEventCompat(touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + ", frameTimeMillis=" + this.e + ')';
    }
}
