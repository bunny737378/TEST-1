package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lqd implements yqd {
    public static final pq6 k = new pq6(new gnd(17), new hnd(10), 29);
    public final c4b a;
    public final c4b b = new c4b(0);
    public final c4b c = new c4b(0);
    public final f4b d = tl8.B(Boolean.FALSE);
    public final c3a e = new c3a();
    public final c4b f = new c4b(Integer.MAX_VALUE);
    public float g;
    public final dy3 h;
    public final m14 i;
    public final m14 j;

    public lqd(int i) {
        this.a = new c4b(i);
        final byte b = 0;
        this.h = new dy3(new iqd(this, b));
        this.i = gzf.a(new et5(this) { // from class: jqd
            public final /* synthetic */ lqd t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0020  */
            @Override // defpackage.et5
            public final Object b() {
                byte b2 = b;
                boolean z = false;
                lqd lqdVar = this.t;
                switch (b2) {
                    case 0:
                        if (lqdVar.a.h() < lqdVar.f.h()) {
                            z = true;
                        }
                        break;
                    default:
                        if (lqdVar.a.h() > 0) {
                            z = true;
                        }
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
        final byte b2 = 1;
        this.j = gzf.a(new et5(this) { // from class: jqd
            public final /* synthetic */ lqd t;

            {
                this.t = this;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0020  */
            @Override // defpackage.et5
            public final Object b() {
                byte b3 = b2;
                boolean z = false;
                lqd lqdVar = this.t;
                switch (b3) {
                    case 0:
                        if (lqdVar.a.h() < lqdVar.f.h()) {
                            z = true;
                        }
                        break;
                    default:
                        if (lqdVar.a.h() > 0) {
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
        return this.h.a();
    }

    @Override // defpackage.yqd
    public final Object b(k4a k4aVar, ut5 ut5Var, ja3 ja3Var) {
        Object objB = this.h.b(k4aVar, ut5Var, ja3Var);
        return objB == jc3.q ? objB : woi.a;
    }

    @Override // defpackage.yqd
    public final boolean c() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final boolean d() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final float e(float f) {
        return this.h.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(int i, x3g x3gVar, la3 la3Var) {
        kqd kqdVar;
        if (la3Var instanceof kqd) {
            kqdVar = (kqd) la3Var;
            int i2 = kqdVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kqdVar.x = i2 - Integer.MIN_VALUE;
            } else {
                kqdVar = new kqd(this, la3Var);
            }
        } else {
            kqdVar = new kqd(this, la3Var);
        }
        Object obj = kqdVar.v;
        int i3 = kqdVar.x;
        if (i3 == 0) {
            d26.N(obj);
            float fH = i - this.a.h();
            kqdVar.x = 1;
            Object objB0 = vbb.b0(this, fH, x3gVar, kqdVar);
            jc3 jc3Var = jc3.q;
            if (objB0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    public final void h(int i) {
        c4b c4bVar = this.a;
        this.f.i(i);
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            if (c4bVar.h() > i) {
                c4bVar.i(i);
            }
        } finally {
            xw2.x(syfVarR, syfVarU, gt5VarE);
        }
    }
}
