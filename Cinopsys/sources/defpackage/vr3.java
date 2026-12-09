package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vr3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vr3(int i, int i2, et5 et5Var, sr9 sr9Var, String str, String str2, boolean z) {
        this.q = (byte) 3;
        this.y = str;
        this.u = z;
        this.w = et5Var;
        this.x = str2;
        this.t = sr9Var;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        Object obj3 = this.x;
        woi woiVar = woi.a;
        Object obj4 = this.t;
        Object obj5 = this.w;
        Object obj6 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                us3.h((et5) obj5, (jw6) obj3, (String) obj6, (sr9) obj4, this.u, (uu5) obj, iK, this.v);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(3073);
                in4.o((ArrayList) obj5, this.x, (gt5) obj6, (sr9) obj4, this.u, (uu5) obj, iK2, this.v);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                zr4.b((String) obj6, (List) obj5, (List) obj3, (gt5) obj4, this.u, (uu5) obj, iK3, this.v);
                break;
            default:
                uu5 uu5Var = (uu5) obj;
                ((Integer) obj2).getClass();
                int iK4 = nal.K(1);
                byte b2 = this.v;
                a7e.T(iK4, b2, (et5) obj5, uu5Var, (sr9) obj4, (String) obj6, (String) obj3, this.u);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vr3(Object obj, Object obj2, Object obj3, sr9 sr9Var, boolean z, int i, int i2, byte b) {
        this.q = b;
        this.w = obj;
        this.x = obj2;
        this.y = obj3;
        this.t = sr9Var;
        this.u = z;
        this.v = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vr3(String str, List list, List list2, gt5 gt5Var, boolean z, int i, int i2) {
        this.q = (byte) 2;
        this.y = str;
        this.w = list;
        this.x = list2;
        this.t = gt5Var;
        this.u = z;
        this.v = i2;
    }
}
