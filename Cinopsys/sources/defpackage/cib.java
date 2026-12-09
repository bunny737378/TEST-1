package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class cib {
    public final ArrayList a;
    public int b;
    public boolean c;
    public p26 d;
    private volatile /* synthetic */ Object interceptors$delegate;

    public cib(p26... p26VarArr) {
        bf3.b();
        this.a = bn1.R(Arrays.copyOf(p26VarArr, p26VarArr.length));
        this.interceptors$delegate = null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f A[LOOP:2: B:31:0x007d->B:32:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[LOOP:1: B:25:0x005c->B:34:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x008e A[EDGE_INSN: B:45:0x008e->B:35:0x008e BREAK  A[LOOP:1: B:25:0x005c->B:34:0x008b], SYNTHETIC] */
    public final Object a(Object obj, Object obj2, ja3 ja3Var) {
        ArrayList arrayList;
        int size;
        int i;
        Object obj3;
        uhb uhbVar;
        List list;
        int size2;
        int i2;
        int size3;
        yb3 yb3VarS = ja3Var.s();
        if (((List) this.interceptors$delegate) == null) {
            int i3 = this.b;
            if (i3 == 0) {
                this.interceptors$delegate = mp4.q;
                this.c = false;
                this.d = null;
            } else {
                ArrayList arrayList2 = this.a;
                if (i3 != 1 || (size3 = arrayList2.size() - 1) < 0) {
                    arrayList = new ArrayList();
                    size = arrayList2.size() - 1;
                    if (size >= 0) {
                        i = 0;
                        while (true) {
                            obj3 = arrayList2.get(i);
                            if (obj3 instanceof uhb) {
                                uhbVar = (uhb) obj3;
                            } else {
                                uhbVar = null;
                            }
                            if (uhbVar != null) {
                                list = uhbVar.c;
                                arrayList.ensureCapacity(list.size() + arrayList.size());
                                size2 = list.size();
                                for (i2 = 0; i2 < size2; i2++) {
                                    arrayList.add(list.get(i2));
                                }
                            }
                            if (i != size) {
                                break;
                            }
                            i++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.c = false;
                    this.d = null;
                } else {
                    int i4 = 0;
                    while (true) {
                        Object obj4 = arrayList2.get(i4);
                        uhb uhbVar2 = obj4 instanceof uhb ? (uhb) obj4 : null;
                        if (uhbVar2 != null && !uhbVar2.c.isEmpty()) {
                            List list2 = uhbVar2.c;
                            uhbVar2.d = true;
                            this.interceptors$delegate = list2;
                            this.c = false;
                            this.d = uhbVar2.a;
                        } else if (i4 != size3) {
                            i4++;
                        } else {
                            arrayList = new ArrayList();
                            size = arrayList2.size() - 1;
                            if (size >= 0) {
                                i = 0;
                                while (true) {
                                    obj3 = arrayList2.get(i);
                                    if (obj3 instanceof uhb) {
                                        uhbVar = (uhb) obj3;
                                    } else {
                                        uhbVar = null;
                                    }
                                    if (uhbVar != null) {
                                        list = uhbVar.c;
                                        arrayList.ensureCapacity(list.size() + arrayList.size());
                                        size2 = list.size();
                                        while (i2 < size2) {
                                            arrayList.add(list.get(i2));
                                        }
                                    }
                                    if (i != size) {
                                        break;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            this.interceptors$delegate = arrayList;
                            this.c = false;
                            this.d = null;
                        }
                    }
                }
            }
        }
        this.c = true;
        List list3 = (List) this.interceptors$delegate;
        list3.getClass();
        boolean zD = d();
        obj2.getClass();
        yb3VarS.getClass();
        return ((eib.a || zD) ? new av3(obj, list3, obj2, yb3VarS) : new njg(obj2, obj, list3)).a(ja3Var, obj2);
    }

    public final uhb b(p26 p26Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == p26Var) {
                uhb uhbVar = new uhb(p26Var, hib.h);
                arrayList.set(i, uhbVar);
                return uhbVar;
            }
            if (obj instanceof uhb) {
                uhb uhbVar2 = (uhb) obj;
                if (uhbVar2.a == p26Var) {
                    return uhbVar2;
                }
            }
        }
        return null;
    }

    public final int c(p26 p26Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == p26Var || ((obj instanceof uhb) && ((uhb) obj).a == p26Var)) {
                return i;
            }
        }
        return -1;
    }

    public abstract boolean d();

    public final boolean e(p26 p26Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj == p26Var) {
                return true;
            }
            if ((obj instanceof uhb) && ((uhb) obj).a == p26Var) {
                return true;
            }
        }
        return false;
    }

    public final void f(p26 p26Var, vt5 vt5Var) {
        p26Var.getClass();
        uhb uhbVarB = b(p26Var);
        if (uhbVarB == null) {
            throw new z0("Phase " + p26Var + " was not registered for this pipeline", (byte) 2);
        }
        List list = (List) this.interceptors$delegate;
        if (!this.a.isEmpty() && list != null && !this.c && (!(list instanceof zc7) || (list instanceof bd7))) {
            if (e77.i(this.d, p26Var)) {
                list.add(vt5Var);
            } else if (p26Var == ql2.S0(this.a) || c(p26Var) == this.a.size() - 1) {
                uhb uhbVarB2 = b(p26Var);
                uhbVarB2.getClass();
                if (uhbVarB2.d) {
                    uhbVarB2.c = new ArrayList(uhbVarB2.c);
                    uhbVarB2.d = false;
                }
                uhbVarB2.c.add(vt5Var);
                list.add(vt5Var);
            }
            this.b++;
            return;
        }
        if (uhbVarB.d) {
            uhbVarB.c = new ArrayList(uhbVarB.c);
            uhbVarB.d = false;
        }
        uhbVarB.c.add(vt5Var);
        this.b++;
        this.interceptors$delegate = null;
        this.c = false;
        this.d = null;
    }
}
