package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nv3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ nv3(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.t = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                s06.b((ArrayList) obj6, (List) obj5, (Set) obj4, (Set) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                qgl.c((Boolean) obj6, (wu0) obj5, (ns7) obj4, (gt5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ul8.h((lod) obj6, (n6a) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }
}
