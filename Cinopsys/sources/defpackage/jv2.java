package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class jv2 {
    public final iqh a;

    public jv2(gv2 gv2Var) {
        gv2Var.getClass();
        iqh iqhVar = new iqh();
        int i = 0;
        ArrayList arrayList = (ArrayList) ze0.M0(new c25[]{new icg((byte) 1), new icg((byte) 0), new wr0()});
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c25 c25Var = (c25) obj;
            if (c25Var instanceof p4b) {
                ((p4b) c25Var).a(iqhVar);
            }
        }
        this.a = new iqh(iqhVar);
    }
}
