package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class j2h extends h2h implements s13 {
    public egi I;
    public s3h J;
    public w4h K;
    public boolean L;
    public final f4b M;
    public final yz N;
    public final gh8 O;
    public p4g P;

    public j2h(egi egiVar, s3h s3hVar, w4h w4hVar, boolean z) {
        this.I = egiVar;
        this.J = s3hVar;
        this.K = w4hVar;
        this.L = z;
        f4b f4bVarB = tl8.B(new a57(0L));
        this.M = f4bVarB;
        this.N = new yz(new rma(q6e.s(this.I, this.J, this.K, ((a57) f4bVarB.getValue()).a)), m7e.b, new rma(4333543705419175690L), 8);
        final byte b = 0;
        gt5 gt5Var = new gt5(this) { // from class: i2h
            public final /* synthetic */ j2h t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b2 = b;
                j2h j2hVar = this.t;
                switch (b2) {
                    case 0:
                        return (rma) j2hVar.N.d();
                    default:
                        ff4 ff4Var = (ff4) obj;
                        w04 w04Var = (w04) bki.p(j2hVar, x13.e);
                        j2hVar.M.setValue(new a57((((long) w04Var.N0(ff4.b(ff4Var.a))) << 32) | (((long) w04Var.N0(ff4.a(ff4Var.a))) & 4294967295L)));
                        return woi.a;
                }
            }
        };
        final byte b2 = 1;
        gt5 gt5Var2 = new gt5(this) { // from class: i2h
            public final /* synthetic */ j2h t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                j2h j2hVar = this.t;
                switch (b3) {
                    case 0:
                        return (rma) j2hVar.N.d();
                    default:
                        ff4 ff4Var = (ff4) obj;
                        w04 w04Var = (w04) bki.p(j2hVar, x13.e);
                        j2hVar.M.setValue(new a57((((long) w04Var.N0(ff4.b(ff4Var.a))) << 32) | (((long) w04Var.N0(ff4.a(ff4Var.a))) & 4294967295L)));
                        return woi.a;
                }
            }
        };
        if (!hh8.a()) {
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
        gh8 gh8Var = new gh8(gt5Var, gt5Var2, Build.VERSION.SDK_INT == 28 ? kjb.a : mjb.a);
        t1(gh8Var);
        this.O = gh8Var;
    }

    @Override // defpackage.h2h, defpackage.nh4
    public final void M0(ei7 ei7Var) {
        ei7Var.a();
        this.O.M0(ei7Var);
    }

    @Override // defpackage.h2h, defpackage.b8e
    public final void Y0(l8e l8eVar) {
        this.O.Y0(l8eVar);
    }

    @Override // defpackage.h2h, defpackage.poa
    public final void h(gca gcaVar) {
        this.O.h(gcaVar);
    }

    @Override // defpackage.rr9
    public final void l1() {
        x1();
    }

    @Override // defpackage.h2h
    public final void w1(egi egiVar, s3h s3hVar, w4h w4hVar, boolean z) {
        egi egiVar2 = this.I;
        s3h s3hVar2 = this.J;
        w4h w4hVar2 = this.K;
        boolean z2 = this.L;
        this.I = egiVar;
        this.J = s3hVar;
        this.K = w4hVar;
        this.L = z;
        if (e77.i(egiVar, egiVar2) && s3hVar == s3hVar2 && e77.i(w4hVar, w4hVar2) && z == z2) {
            return;
        }
        x1();
    }

    public final void x1() {
        p4g p4gVar = this.P;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.P = null;
        if (hh8.a()) {
            if (!this.L && (((rma) this.N.d()).a & 9223372034707292159L) != 9205357640488583168L) {
                i53.A(h1(), null, lc3.v, new l26(this, ja3Var, (byte) 29), 1);
            }
            this.P = i53.A(h1(), null, null, new sbe(this, ja3Var, (byte) 23), 3);
        }
    }
}
