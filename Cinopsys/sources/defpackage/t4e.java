package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class t4e extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ d5e y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t4e(d5e d5eVar, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = d5eVar;
        this.z = str;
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
        return ((t4e) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        String str = this.z;
        d5e d5eVar = this.y;
        switch (b) {
            case 0:
                return new t4e(d5eVar, str, ja3Var, (byte) 0);
            default:
                return new t4e(d5eVar, str, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        d5e d5eVar = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    w1j w1jVar = d5eVar.h;
                    this.x = true;
                    obj = leg.M0(this, new o1j(this.z, ja3Var, (byte) 4), w1jVar.a, true, false);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return Boolean.valueOf(!((Collection) obj).isEmpty());
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    w1j w1jVar2 = d5eVar.h;
                    this.x = true;
                    obj = leg.M0(this, new m1j(this.z, "movie", "unknown", null, (byte) 1), w1jVar2.a, true, false);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return Boolean.valueOf(!((Collection) obj).isEmpty());
        }
    }
}
