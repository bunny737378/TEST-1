package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i32 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ i32(Object obj, int i, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
        this.v = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        Object obj2 = this.v;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                float[] fArr = (float[]) obj3;
                float[] fArr2 = (float[]) obj2;
                god godVar = (god) obj;
                godVar.getClass();
                godVar.e(fArr[i], 56.0f);
                int i2 = i + 1;
                godVar.d(fArr[i2], 56.0f);
                godVar.d(fArr2[i2], 92.0f);
                godVar.d(fArr2[i], 92.0f);
                godVar.m();
                return woiVar;
            case 1:
                ri7 ri7Var = (ri7) obj;
                ui7 ui7VarQ = vi7.q();
                String canonicalName = ((ag2) obj3).getClass().getCanonicalName();
                ui7VarQ.d();
                ((vi7) ui7VarQ.t).t(canonicalName);
                ui7VarQ.d();
                ((vi7) ui7VarQ.t).s(i);
                ui7VarQ.d();
                ((vi7) ui7VarQ.t).r((String) obj2);
                vi7 vi7Var = (vi7) ui7VarQ.b();
                ri7Var.d();
                ((ej7) ri7Var.t).A(vi7Var);
                return woiVar;
            case 2:
                ri7 ri7Var2 = (ri7) obj;
                yi7 yi7VarQ = zi7.q();
                String canonicalName2 = ((ag2) obj3).getClass().getCanonicalName();
                yi7VarQ.d();
                ((zi7) yi7VarQ.t).t(canonicalName2);
                yi7VarQ.d();
                ((zi7) yi7VarQ.t).r(i);
                Parcel parcelObtain = Parcel.obtain();
                ((Bundle) obj2).writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                tt1 tt1VarE = yt1.e(bArrMarshall, 0, bArrMarshall.length);
                yi7VarQ.d();
                ((zi7) yi7VarQ.t).s(tt1VarE);
                zi7 zi7Var = (zi7) yi7VarQ.b();
                ri7Var2.d();
                ((ej7) ri7Var2.t).C(zi7Var);
                return woiVar;
            case 3:
                w04 w04Var = (w04) obj3;
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                ((mzf) obj2).put(Integer.valueOf(i), new k3b(new cf4(w04Var.k0(Float.intBitsToFloat((int) (i53.H(dh7Var) >> 32)))), new cf4(w04Var.h0((int) (dh7Var.a() >> 32)))));
                return woiVar;
            case 4:
                yz yzVar = (yz) obj3;
                yz yzVar2 = (yz) obj2;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (xcdVar.I >> 32));
                if (fIntBitsToFloat < 1.0f) {
                    fIntBitsToFloat = 1.0f;
                }
                float fT = (zsk.t(((Number) yzVar2.d()).floatValue(), 0.0f, 1.0f) * zsk.t(1.0f - (Math.abs(((Number) yzVar.d()).floatValue() - ((i - 0.5f) * fIntBitsToFloat)) / fIntBitsToFloat), 0.0f, 1.0f) * 0.3f) + 1.0f;
                xcdVar.o(fT);
                xcdVar.p(fT);
                return woiVar;
            case 5:
                e4a e4aVar = (e4a) obj2;
                ea8 ea8Var = ((wu3) ((List) obj3).get(((Integer) obj).intValue() - i)).a;
                e4aVar.setValue(ea8Var.equals((ea8) e4aVar.getValue()) ? null : ea8Var);
                return woiVar;
            case 6:
                int iIntValue = ((Integer) obj).intValue();
                return ((ArrayList) obj3).get(iIntValue) + " " + x7g.g(((pr7) ((ArrayList) obj2).get(iIntValue)).b / i);
            default:
                iyi iyiVar = (iyi) obj3;
                lib libVar = (lib) obj2;
                kib kibVar = (kib) obj;
                int i3 = iyiVar.t;
                r2h r2hVar = iyiVar.q;
                agi agiVar = iyiVar.u;
                v4h v4hVar = (v4h) iyiVar.v.b();
                r2hVar.a(dsa.q, s6e.F(kibVar, i3, agiVar, v4hVar != null ? v4hVar.a : null, false, libVar.q), i, libVar.t);
                kib.m(kibVar, libVar, 0, Math.round(-r2hVar.a.h()));
                return woiVar;
        }
    }

    public /* synthetic */ i32(Object obj, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = i;
    }
}
