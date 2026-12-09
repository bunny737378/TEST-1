package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r3k extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ b4k y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r3k(b4k b4kVar, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = b4kVar;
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
        return ((r3k) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        String str = this.z;
        b4k b4kVar = this.y;
        switch (b) {
            case 0:
                return new r3k(b4kVar, str, ja3Var, (byte) 0);
            default:
                return new r3k(b4kVar, str, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws xvj {
        byte b = this.w;
        String str = this.z;
        b4k b4kVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                h1k h1kVar = b4kVar.a;
                this.x = true;
                obj = h1kVar.b(str, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                x0k x0kVar = (x0k) obj;
                if (x0kVar != null) {
                    return x0kVar;
                }
                w46.g(hi2.c(404));
                return null;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                h1k h1kVar2 = b4kVar.a;
                this.x = true;
                obj = h1kVar2.e(str, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                List list = (List) obj;
                if (list != null) {
                    return list;
                }
                w46.g(hi2.c(404));
                return null;
        }
    }
}
