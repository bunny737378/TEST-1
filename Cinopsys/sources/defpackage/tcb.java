package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class tcb implements vcb {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public /* synthetic */ tcb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.vcb
    public final vcb a(Object obj, c2g c2gVar, int i, int i2) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                Object[] objArr = (Object[]) obj2;
                Object[] objArr2 = (Object[]) obj3;
                int iHashCode = objArr2[0].hashCode();
                if (iHashCode != i) {
                    return ucb.c(new tcb(obj, c2gVar, b3), i, this, iHashCode, i2);
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= objArr2.length) {
                        i3 = -1;
                    } else if (objArr2[i3] != obj) {
                        i3++;
                    }
                }
                if (i3 != -1) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr2.length);
                    objArrCopyOf[i3] = obj;
                    objArrCopyOf2[i3] = c2gVar;
                    return new tcb(objArrCopyOf, objArrCopyOf2, b2);
                }
                Object[] objArrCopyOf3 = Arrays.copyOf(objArr2, objArr2.length + 1);
                Object[] objArrCopyOf4 = Arrays.copyOf(objArr, objArr2.length + 1);
                objArrCopyOf3[objArr2.length] = obj;
                objArrCopyOf4[objArr2.length] = c2gVar;
                return new tcb(objArrCopyOf3, objArrCopyOf4, b2);
            default:
                int iHashCode2 = obj3.hashCode();
                if (iHashCode2 != i) {
                    return ucb.c(new tcb(obj, c2gVar, b3), i, this, iHashCode2, i2);
                }
                return obj3 == obj ? new tcb(obj, c2gVar, b3) : new tcb(new Object[]{obj3, obj}, new Object[]{(c2g) obj2, c2gVar}, b2);
        }
    }

    @Override // defpackage.vcb
    public final Object b(int i, int i2, Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                int i3 = 0;
                while (true) {
                    Object[] objArr = (Object[]) obj3;
                    if (i3 >= objArr.length) {
                        return null;
                    }
                    if (objArr[i3] == obj) {
                        return ((Object[]) obj2)[i3];
                    }
                    i3++;
                }
                break;
            default:
                if (obj3 == obj) {
                    return (c2g) obj2;
                }
                return null;
        }
    }

    @Override // defpackage.vcb
    public final int size() {
        switch (this.a) {
            case 0:
                return ((Object[]) this.c).length;
            default:
                return 1;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object[] objArr = (Object[]) obj;
                StringBuilder sb = new StringBuilder("CollisionLeaf(");
                for (int i = 0; i < objArr.length; i++) {
                    sb.append("(key=");
                    sb.append(((Object[]) obj2)[i]);
                    sb.append(" value=");
                    sb.append(objArr[i]);
                    sb.append(") ");
                }
                sb.append(")");
                return sb.toString();
            default:
                return String.format("Leaf(key=%s value=%s)", obj2, (c2g) obj);
        }
    }
}
