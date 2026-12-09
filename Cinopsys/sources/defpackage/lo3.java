package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lo3 extends ojg implements gt5 {
    public final /* synthetic */ byte w = 0;
    public byte x;
    public final /* synthetic */ mp3 y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo3(bm2 bm2Var, mp3 mp3Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = bm2Var;
        this.y = mp3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((lo3) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.z;
        mp3 mp3Var = this.y;
        switch (b) {
            case 0:
                return new lo3((bm2) obj, mp3Var, ja3Var);
            default:
                return new lo3(mp3Var, (ut5) obj, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        nn3 nn3Var;
        byte b = this.w;
        Object obj2 = this.z;
        jc3 jc3Var = jc3.q;
        mp3 mp3Var = this.y;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                bm2 bm2Var = (bm2) obj2;
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    ho3 ho3Var = new ho3(mp3Var, ja3Var, (byte) 0);
                    List list = (List) bm2Var.w;
                    if (list == null || list.isEmpty()) {
                        this.x = (byte) 1;
                        obj = mp3Var.h(false, ho3Var, this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        nn3Var = (nn3) obj;
                    } else {
                        r57 r57VarD = mp3Var.d();
                        ko3 ko3Var = new ko3(mp3Var, ho3Var, bm2Var, null);
                        this.x = (byte) 2;
                        obj = r57VarD.a(this, ko3Var);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        nn3Var = (nn3) obj;
                    }
                } else if (b2 == 1) {
                    d26.N(obj);
                    nn3Var = (nn3) obj;
                } else {
                    if (b2 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    nn3Var = (nn3) obj;
                }
                return mp3Var.h.G(nn3Var);
            default:
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    this.x = (byte) 1;
                    obj = null;
                } else {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            d26.N(obj);
                            return obj;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                mfc mfcVar = (mfc) obj;
                yb3 yb3Var = this.t;
                yb3Var.getClass();
                fsi fsiVar = (fsi) yb3Var.R(xe8.b0);
                if (fsiVar != null) {
                    fsiVar.a(mp3Var);
                }
                fsi fsiVar2 = new fsi(fsiVar, mp3Var);
                oy0 oy0Var = new oy0(mp3Var, (ut5) obj2, mfcVar, (ja3) null);
                this.x = (byte) 2;
                Object objT = i53.T(fsiVar2, oy0Var, this);
                return objT == jc3Var ? jc3Var : objT;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo3(mp3 mp3Var, ut5 ut5Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = mp3Var;
        this.z = ut5Var;
    }
}
