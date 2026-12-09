package defpackage;

import android.content.Context;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class u93 {
    public volatile Object a;
    public Object b;

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    public final xdl a(final zal zalVar) {
        final ldl ldlVar = (ldl) this.a;
        ldl ldlVar2 = xdl.i;
        if (ldlVar != ldlVar2) {
            n14 n14Var = xdl.h;
            n14Var.getClass();
            final boolean[] zArr = new boolean[1];
            Context context = zalVar.b;
            String str = ldlVar.d;
            if (str == null) {
                str = (String) ldlVar.a.apply(context);
                ldlVar.d = str;
            }
            mdl mdlVar = (mdl) n14Var.a.computeIfAbsent(str, new Function() { // from class: vdl
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    mdl mdlVar2 = new mdl(new xdl(zalVar, ldlVar));
                    zArr[0] = true;
                    return mdlVar2;
                }
            });
            if (zArr[0]) {
                afl aflVar = zalVar.f;
                hnk hnkVar = hnk.w;
                if (val.a()) {
                    kel.a(context, null, new j7k());
                } else {
                    ucl uclVarD = aflVar.d();
                    if (uclVarD.v() && uclVarD.A().contains(hnkVar) && uclVarD.G()) {
                        kel.a(context, null, new j7k());
                    } else {
                        kel.a(context, new mxi((Object) n14Var, (byte) 8), new iyk((byte) 15));
                    }
                }
            }
            this.b = mdlVar.a;
            this.a = ldlVar2;
        }
        return (xdl) this.b;
    }
}
