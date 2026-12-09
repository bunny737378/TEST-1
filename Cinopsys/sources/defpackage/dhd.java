package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dhd extends zh7 {
    public static final dhd c = new dhd("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dhd(String str, byte b) {
        super(str);
        this.b = b;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        switch (this.b) {
            case 0:
                int size = list.size();
                np4 np4Var = np4.q;
                if (size == 0) {
                    return ab9Var.a0(g63.j(j), g63.i(j), np4Var, new u3d((byte) 6));
                }
                if (size == 1) {
                    lib libVarI = ((sa9) list.get(0)).I(j);
                    return ab9Var.a0(h63.g(libVarI.q, j), h63.f(libVarI.t, j), np4Var, new p0(libVarI, (byte) 8));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    lib libVarI2 = ((sa9) list.get(i)).I(j);
                    iMax = Math.max(libVarI2.q, iMax);
                    iMax2 = Math.max(libVarI2.t, iMax2);
                    arrayList.add(libVarI2);
                }
                return ab9Var.a0(h63.g(iMax, j), h63.f(iMax2, j), np4Var, new u00(arrayList, (byte) 2));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
