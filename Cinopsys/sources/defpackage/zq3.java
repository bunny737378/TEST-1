package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zq3 extends rt3 {
    public static final yq3 Companion = new yq3();
    public final long a;
    public final int b;

    public /* synthetic */ zq3(int i, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    @Override // defpackage.rt3
    public final int a() {
        return this.b;
    }

    @Override // defpackage.rt3
    public final int b() {
        return 0;
    }

    @Override // defpackage.rt3
    public final int c() {
        return 0;
    }

    @Override // defpackage.rt3
    public final int e() {
        return 0;
    }

    @Override // defpackage.rt3
    public final int f() {
        return 0;
    }

    @Override // defpackage.rt3
    public final long g() {
        return this.a;
    }

    public zq3(int i, long j) {
        this.a = j;
        this.b = i;
    }

    public zq3(int i, int i2, int i3) {
        this(i3, nal.I(i, i2));
    }
}
