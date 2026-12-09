package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jr {
    public final gt5 a;
    public gt5 b;
    public pq c;
    public tji d;
    public ev3 e;
    public final f4b g;
    public final f4b h;
    public final m14 i;
    public final b4b k;
    public final f4b l;
    public final f4b m;
    public final ir n;
    public final r4a f = new r4a();
    public final b4b j = new b4b(Float.NaN);

    public jr(Enum r4, gt5 gt5Var) {
        this.a = new n3((byte) 3);
        this.g = tl8.B(r4);
        this.h = tl8.B(r4);
        final byte b = 0;
        this.i = gzf.a(new et5(this) { // from class: er
            public final /* synthetic */ jr t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b2 = b;
                jr jrVar = this.t;
                switch (b2) {
                    case 0:
                        Object value = jrVar.l.getValue();
                        if (value != null) {
                            return value;
                        }
                        float fH = jrVar.j.h();
                        f4b f4bVar = jrVar.g;
                        if (Float.isNaN(fH)) {
                            return f4bVar.getValue();
                        }
                        float f = jrVar.c().f(f4bVar.getValue());
                        if (Float.isNaN(f) || fH == f) {
                            return f4bVar.getValue();
                        }
                        Object objA = jrVar.c().a(fH);
                        return objA == null ? f4bVar.getValue() : objA;
                    default:
                        float f2 = jrVar.c().f(jrVar.h.getValue());
                        float f3 = jrVar.c().f(jrVar.i.getValue()) - f2;
                        float fAbs = Math.abs(f3);
                        float f4 = 1.0f;
                        if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                            float f5 = (jrVar.f() - f2) / f3;
                            if (f5 < 1.0E-6f) {
                                f4 = 0.0f;
                            } else if (f5 <= 0.999999f) {
                                f4 = f5;
                            }
                        }
                        return Float.valueOf(f4);
                }
            }
        });
        final byte b2 = 1;
        new m14(new et5(this) { // from class: er
            public final /* synthetic */ jr t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b3 = b2;
                jr jrVar = this.t;
                switch (b3) {
                    case 0:
                        Object value = jrVar.l.getValue();
                        if (value != null) {
                            return value;
                        }
                        float fH = jrVar.j.h();
                        f4b f4bVar = jrVar.g;
                        if (Float.isNaN(fH)) {
                            return f4bVar.getValue();
                        }
                        float f = jrVar.c().f(f4bVar.getValue());
                        if (Float.isNaN(f) || fH == f) {
                            return f4bVar.getValue();
                        }
                        Object objA = jrVar.c().a(fH);
                        return objA == null ? f4bVar.getValue() : objA;
                    default:
                        float f2 = jrVar.c().f(jrVar.h.getValue());
                        float f3 = jrVar.c().f(jrVar.i.getValue()) - f2;
                        float fAbs = Math.abs(f3);
                        float f4 = 1.0f;
                        if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                            float f5 = (jrVar.f() - f2) / f3;
                            if (f5 < 1.0E-6f) {
                                f4 = 0.0f;
                            } else if (f5 <= 0.999999f) {
                                f4 = f5;
                            }
                        }
                        return Float.valueOf(f4);
                }
            }
        }, ya6.L);
        this.k = new b4b(0.0f);
        this.l = tl8.B(null);
        this.m = tl8.B(new qw3(mp4.q, new float[0]));
        this.n = new ir(this);
        this.a = gt5Var;
    }

    public static Object b(jr jrVar, vt5 vt5Var, la3 la3Var) {
        Object objA = jrVar.f.a(k4a.q, new c8((byte) 2, null, jrVar, vt5Var), la3Var);
        return objA == jc3.q ? objA : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object obj, k4a k4aVar, wt5 wt5Var, la3 la3Var) {
        gr grVar;
        if (la3Var instanceof gr) {
            grVar = (gr) la3Var;
            int i = grVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                grVar.x = i - Integer.MIN_VALUE;
            } else {
                grVar = new gr(this, la3Var);
            }
        } else {
            grVar = new gr(this, la3Var);
        }
        Object obj2 = grVar.v;
        int i2 = grVar.x;
        f4b f4bVar = this.l;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(obj2);
                if (c().c(obj)) {
                    r4a r4aVar = this.f;
                    hr hrVar = new hr(this, obj, wt5Var, ja3Var, (byte) 0);
                    grVar.x = 1;
                    Object objA = r4aVar.a(k4aVar, hrVar, grVar);
                    jc3 jc3Var = jc3.q;
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else if (((Boolean) this.a.j(obj)).booleanValue()) {
                    this.h.setValue(obj);
                    this.g.setValue(obj);
                }
                return woi.a;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj2);
            f4bVar.setValue(null);
            return woi.a;
        } catch (Throwable th) {
            f4bVar.setValue(null);
            throw th;
        }
    }

    public final qw3 c() {
        return (qw3) this.m.getValue();
    }

    public final boolean d() {
        return (this.b == null || this.c == null || this.d == null || this.e == null) ? false : true;
    }

    public final float e(float f) {
        b4b b4bVar = this.j;
        return zsk.t((Float.isNaN(b4bVar.h()) ? 0.0f : b4bVar.h()) + f, c().e(), c().d());
    }

    public final float f() {
        b4b b4bVar = this.j;
        if (Float.isNaN(b4bVar.h())) {
            m17.c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return b4bVar.h();
    }
}
