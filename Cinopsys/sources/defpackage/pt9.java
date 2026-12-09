package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pt9 extends tca {
    public final /* synthetic */ z93 f;
    public final ztk g;
    public final rt9 h;
    public final rp1 i;
    public p4g j;

    public pt9(z93 z93Var, nrd nrdVar, ztk ztkVar, vqd vqdVar, w04 w04Var, rt9 rt9Var) {
        super(nrdVar, vqdVar, w04Var);
        this.f = z93Var;
        this.g = ztkVar;
        this.h = rt9Var;
        this.i = rn3.d(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(pt9 pt9Var, o1d o1dVar, n1d n1dVar, o1d o1dVar2, long j, la3 la3Var) {
        ot9 ot9Var;
        boolean z;
        if (la3Var instanceof ot9) {
            ot9Var = (ot9) la3Var;
            int i = ot9Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ot9Var.A = i - Integer.MIN_VALUE;
            } else {
                ot9Var = new ot9(la3Var);
            }
        } else {
            ot9Var = new ot9(la3Var);
        }
        Object objW = ot9Var.z;
        int i2 = ot9Var.A;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objW);
            if (j < 0) {
                return Boolean.FALSE;
            }
            xw2 xw2Var = uk4.t;
            long jE0 = bki.e0(j, yk4.MILLISECONDS);
            l26 l26Var = new l26(pt9Var, ja3Var, (byte) 13);
            ot9Var.v = pt9Var;
            ot9Var.w = o1dVar;
            ot9Var.x = n1dVar;
            ot9Var.y = o1dVar2;
            ot9Var.A = 1;
            objW = bv3.W(bf3.g0(jE0), l26Var, ot9Var);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o1dVar2 = ot9Var.y;
            n1dVar = ot9Var.x;
            o1dVar = ot9Var.w;
            pt9Var = ot9Var.v;
            d26.N(objW);
        }
        lt9 lt9Var = (lt9) objW;
        if (lt9Var != null) {
            long j2 = lt9Var.b;
            long j3 = lt9Var.a;
            ((lt9) o1dVar.q).getClass();
            o1dVar.q = new lt9(j3, j2);
            z93 z93Var = pt9Var.f;
            n1dVar.q = z93Var.m(j3);
            o1dVar2.q = z93Var.g();
            oj8 oj8Var = pt9Var.e;
            ((sxi) oj8Var.t).a(Float.intBitsToFloat((int) (j3 >> 32)), j2);
            ((sxi) oj8Var.u).a(Float.intBitsToFloat((int) (j3 & 4294967295L)), j2);
            z = !z93Var.e(n1dVar.q);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static lt9 i(rp1 rp1Var) {
        lt9 lt9Var = null;
        c9e c9eVarV = e9e.v(new uca(new kt9(rp1Var, (byte) 0), null));
        while (c9eVarV.hasNext()) {
            lt9 lt9VarA = (lt9) c9eVarV.next();
            if (lt9Var != null) {
                lt9VarA = lt9Var.a(lt9VarA);
            }
            lt9Var = lt9VarA;
        }
        return lt9Var;
    }

    @Override // defpackage.tca
    public final boolean c(bmb bmbVar) {
        long j;
        w04 w04Var = this.c;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.g.t;
        int i = Build.VERSION.SDK_INT;
        float f = -(i > 26 ? bs.t(viewConfiguration) : w04Var.y0(64.0f));
        float f2 = -(i > 26 ? bs.p(viewConfiguration) : w04Var.y0(64.0f));
        List list = bmbVar.a;
        rma rmaVar = new rma(0L);
        int size = list.size();
        int i2 = 0;
        while (true) {
            j = rmaVar.a;
            if (i2 >= size) {
                break;
            }
            rmaVar = new rma(rma.i(j, ((jmb) list.get(i2)).j));
            i2++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f)) & 4294967295L);
        if (ck7.s(this.h.t, z93.b(this.f.m(jFloatToRawIntBits)))) {
            return !(this.i.j(new lt9(jFloatToRawIntBits, ((jmb) ql2.K0(bmbVar.a)).b)) instanceof i42);
        }
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object f(lt9 lt9Var, float f, float f2, la3 la3Var) {
        mt9 mt9Var;
        n1d n1dVar;
        float f3;
        float f4;
        long jA;
        if (la3Var instanceof mt9) {
            mt9Var = (mt9) la3Var;
            int i = mt9Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                mt9Var.A = i - Integer.MIN_VALUE;
            } else {
                mt9Var = new mt9(this, la3Var);
            }
        } else {
            mt9Var = new mt9(this, la3Var);
        }
        mt9 mt9Var2 = mt9Var;
        Object obj = mt9Var2.y;
        int i2 = mt9Var2.A;
        oj8 oj8Var = this.e;
        woi woiVar = woi.a;
        z93 z93Var = this.f;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            o1d o1dVar = new o1d();
            o1dVar.q = lt9Var;
            long j = lt9Var.b;
            long j2 = lt9Var.a;
            ((sxi) oj8Var.t).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
            ((sxi) oj8Var.u).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
            lt9 lt9VarI = i(this.i);
            if (lt9VarI != null) {
                long j3 = lt9VarI.b;
                long j4 = lt9VarI.a;
                ((sxi) oj8Var.t).a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
                ((sxi) oj8Var.u).a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
                o1dVar.q = ((lt9) o1dVar.q).a(lt9VarI);
            }
            n1d n1dVar2 = new n1d();
            long jM = z93Var.m(((lt9) o1dVar.q).a);
            n1dVar2.q = jM;
            if (!z93Var.e(jM)) {
                o1d o1dVar2 = new o1d();
                o1dVar2.q = z93Var.g();
                ut5 nt9Var = new nt9(this, o1dVar2, n1dVar2, o1dVar, f, f2, null);
                mt9Var2.v = n1dVar2;
                mt9Var2.w = f;
                mt9Var2.x = f2;
                mt9Var2.A = 1;
                if (e(nt9Var, mt9Var2) != obj2) {
                    n1dVar = n1dVar2;
                    f3 = f;
                    f4 = f2;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f4 = mt9Var2.x;
        f3 = mt9Var2.w;
        n1dVar = mt9Var2.v;
        d26.N(obj);
        long jA2 = qsh.a(((sxi) oj8Var.t).b(Float.MAX_VALUE), ((sxi) oj8Var.u).b(Float.MAX_VALUE));
        if (qxi.c(jA2)) {
            float fB = z93.b(z93Var.k(1000.0f, z93Var.k(Math.min(z93Var.j(n1dVar.q) / 100.0f, f4), z93Var.h(n1dVar.q))));
            if (fB == 0.0f) {
                jA = 0;
            } else {
                jA = ((Boolean) z93Var.q.b()).booleanValue() ? qsh.a(0.0f, fB) : qsh.a(fB, 0.0f);
            }
            jA2 = jA;
        }
        qxi qxiVar = new qxi(jA2);
        mt9Var2.v = null;
        mt9Var2.w = f3;
        mt9Var2.x = f4;
        mt9Var2.A = 2;
        return this.b.p(qxiVar, mt9Var2) == obj2 ? obj2 : woiVar;
    }

    public final void h(hc3 hc3Var) {
        if (this.j == null) {
            this.j = i53.A(hc3Var, null, null, new cr(this, null, (byte) 19), 3);
        }
    }
}
