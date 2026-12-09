package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v00 implements wa9 {
    public final v20 a;
    public boolean b;

    public v00(v20 v20Var) {
        this.a = v20Var;
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iD = ((sa9) list.get(0)).D(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iD2 = ((sa9) list.get(i2)).D(i);
                if (iD2 > iD) {
                    iD = iD2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iD;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            lib libVarI = ((sa9) list.get(i)).I(j);
            iMax = Math.max(iMax, libVarI.q);
            iMax2 = Math.max(iMax2, libVarI.t);
            arrayList.add(libVarI);
        }
        boolean zU0 = ab9Var.u0();
        v20 v20Var = this.a;
        if (zU0) {
            this.b = true;
            v20Var.b.setValue(new a57((((long) iMax) << 32) | (((long) iMax2) & 4294967295L)));
        } else if (!this.b) {
            v20Var.b.setValue(new a57((((long) iMax) << 32) | (((long) iMax2) & 4294967295L)));
        }
        return ab9Var.a0(iMax, iMax2, np4.q, new u00(arrayList, (byte) 0));
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iU = ((sa9) list.get(0)).u(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iU2 = ((sa9) list.get(i2)).u(i);
                if (iU2 > iU) {
                    iU = iU2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iU;
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iD = ((sa9) list.get(0)).d(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iD2 = ((sa9) list.get(i2)).d(i);
                if (iD2 > iD) {
                    iD = iD2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iD;
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iE0 = ((sa9) list.get(0)).e0(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iE1 = ((sa9) list.get(i2)).e0(i);
                if (iE1 > iE0) {
                    iE0 = iE1;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iE0;
    }
}
