package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qy2 {
    public final List a;
    public final List b;
    public final List c;
    public List d;
    public List e;
    public final cvg f;
    public final cvg g;

    public qy2(List list, List list2, List list3, List list4, List list5) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        final byte b = 0;
        this.f = new cvg(new et5(this) { // from class: oy2
            public final /* synthetic */ qy2 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b2 = b;
                mp4 mp4Var = mp4.q;
                int i = 0;
                qy2 qy2Var = this.t;
                switch (b2) {
                    case 0:
                        List list6 = qy2Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            vl2.x0(arrayList, (List) ((et5) list6.get(i)).b());
                            i++;
                        }
                        qy2Var.d = mp4Var;
                        return arrayList;
                    default:
                        List list7 = qy2Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            vl2.x0(arrayList2, (List) ((et5) list7.get(i)).b());
                            i++;
                        }
                        qy2Var.e = mp4Var;
                        return arrayList2;
                }
            }
        });
        final byte b2 = 1;
        this.g = new cvg(new et5(this) { // from class: oy2
            public final /* synthetic */ qy2 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b3 = b2;
                mp4 mp4Var = mp4.q;
                int i = 0;
                qy2 qy2Var = this.t;
                switch (b3) {
                    case 0:
                        List list6 = qy2Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            vl2.x0(arrayList, (List) ((et5) list6.get(i)).b());
                            i++;
                        }
                        qy2Var.d = mp4Var;
                        return arrayList;
                    default:
                        List list7 = qy2Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            vl2.x0(arrayList2, (List) ((et5) list7.get(i)).b());
                            i++;
                        }
                        qy2Var.e = mp4Var;
                        return arrayList2;
                }
            }
        });
    }
}
