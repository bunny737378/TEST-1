package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lfk extends ojg implements ut5 {
    public final /* synthetic */ Serializable A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ mfk y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lfk(Serializable serializable, mfk mfkVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = serializable;
        this.y = mfkVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((lfk) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        mfk mfkVar = this.y;
        Serializable serializable = this.A;
        switch (b) {
            case 0:
                lfk lfkVar = new lfk((ArrayList) serializable, mfkVar, ja3Var, (byte) 0);
                lfkVar.z = obj;
                return lfkVar;
            default:
                return new lfk((String) serializable, mfkVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str;
        byte b = this.w;
        mfk mfkVar = this.y;
        Serializable serializable = this.A;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                hc3 hc3Var = (hc3) this.z;
                List listY1 = ql2.y1(ql2.C1((ArrayList) serializable));
                ArrayList arrayList = new ArrayList(rl2.t0(listY1, 10));
                Iterator it = listY1.iterator();
                while (it.hasNext()) {
                    arrayList.add(i53.c(hc3Var, null, new lfk((String) it.next(), mfkVar, ja3Var, b2), 3));
                }
                this.x = true;
                Object objT = jn4.t(arrayList, this);
                return objT == jc3Var ? jc3Var : objT;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    String str2 = (String) serializable;
                    this.z = str2;
                    this.x = true;
                    Serializable serializableG = mfkVar.g(str2, this);
                    if (serializableG == jc3Var) {
                        return jc3Var;
                    }
                    obj = serializableG;
                    str = str2;
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = (String) this.z;
                    d26.N(obj);
                }
                return new k3b(str, obj);
        }
    }
}
