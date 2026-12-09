package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class yya extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ String x;
    public /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yya(byte b) {
        super(3, null);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        String str = (String) obj;
        String str2 = (String) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                yya yyaVar = new yya(b2, ja3Var, (byte) 0);
                yyaVar.x = str;
                yyaVar.y = str2;
                return yyaVar.x(woiVar);
            case 1:
                yya yyaVar2 = new yya(b2, ja3Var, (byte) 1);
                yyaVar2.x = str;
                yyaVar2.y = str2;
                return yyaVar2.x(woiVar);
            case 2:
                yya yyaVar3 = new yya(b2, ja3Var, (byte) 2);
                yyaVar3.x = str;
                yyaVar3.y = str2;
                return yyaVar3.x(woiVar);
            default:
                yya yyaVar4 = new yya(b2, ja3Var, b2);
                yyaVar4.x = str;
                yyaVar4.y = str2;
                return yyaVar4.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                String str = this.x;
                String str2 = this.y;
                d26.N(obj);
                return new k3b(str, str2);
            case 1:
                String str3 = this.x;
                String str4 = this.y;
                d26.N(obj);
                List listO = ncc.o(str3);
                Set setN = ncc.n(str4);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listO) {
                    if (!setN.contains((i1f) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                return !arrayList.isEmpty() ? arrayList : listO;
            case 2:
                String str5 = this.x;
                String str6 = this.y;
                d26.N(obj);
                List listM = ncc.m(str5);
                Set setL = ncc.l(str6);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listM) {
                    if (!setL.contains((a1a) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                return !arrayList2.isEmpty() ? arrayList2 : listM;
            default:
                String str7 = this.x;
                String str8 = this.y;
                d26.N(obj);
                List listO2 = ncc.o(str7);
                Set setN2 = ncc.n(str8);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : listO2) {
                    if (!setN2.contains((i1f) obj4)) {
                        arrayList3.add(obj4);
                    }
                }
                return !arrayList3.isEmpty() ? arrayList3 : listO2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yya(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
