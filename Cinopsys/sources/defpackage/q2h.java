package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q2h implements yqd {
    public final /* synthetic */ yqd a;
    public final m14 b;
    public final m14 c;

    public q2h(yqd yqdVar, final r2h r2hVar) {
        this.a = yqdVar;
        final byte b = 0;
        this.b = gzf.a(new et5() { // from class: p2h
            /* JADX WARN: Code duplicated, block: B:9:0x0025  */
            @Override // defpackage.et5
            public final Object b() {
                byte b2 = b;
                boolean z = false;
                r2h r2hVar2 = r2hVar;
                switch (b2) {
                    case 0:
                        if (r2hVar2.a.h() < r2hVar2.b.h()) {
                            z = true;
                        }
                        break;
                    default:
                        if (r2hVar2.a.h() > 0.0f) {
                            z = true;
                        }
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
        final byte b2 = 1;
        this.c = gzf.a(new et5() { // from class: p2h
            /* JADX WARN: Code duplicated, block: B:9:0x0025  */
            @Override // defpackage.et5
            public final Object b() {
                byte b3 = b2;
                boolean z = false;
                r2h r2hVar2 = r2hVar;
                switch (b3) {
                    case 0:
                        if (r2hVar2.a.h() < r2hVar2.b.h()) {
                            z = true;
                        }
                        break;
                    default:
                        if (r2hVar2.a.h() > 0.0f) {
                            z = true;
                        }
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    @Override // defpackage.yqd
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.yqd
    public final Object b(k4a k4aVar, ut5 ut5Var, ja3 ja3Var) {
        return this.a.b(k4aVar, ut5Var, ja3Var);
    }

    @Override // defpackage.yqd
    public final boolean c() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final boolean d() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final float e(float f) {
        return this.a.e(f);
    }
}
