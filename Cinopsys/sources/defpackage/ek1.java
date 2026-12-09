package defpackage;

import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class ek1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fy1 t;

    public /* synthetic */ ek1(fy1 fy1Var, byte b) {
        this.q = b;
        this.t = fy1Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        fy1 fy1Var = this.t;
        switch (b) {
            case 0:
                dbg.m0(fy1Var, Collections.unmodifiableMap(((ucd) obj).u));
                break;
            case 1:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                dbg.n0(fy1Var, new yjc(ujcVar, null));
                break;
            case 2:
                String str = (String) obj;
                str.getClass();
                dbg.m0(fy1Var, str);
                break;
            case 3:
                ujc ujcVar2 = (ujc) obj;
                ujcVar2.getClass();
                dbg.n0(fy1Var, new yjc(ujcVar2, null));
                break;
            case 4:
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                dbg.m0(fy1Var, pl3Var);
                break;
            default:
                ujc ujcVar3 = (ujc) obj;
                ujcVar3.getClass();
                dbg.n0(fy1Var, new yjc(ujcVar3, null));
                break;
        }
        return woiVar;
    }
}
