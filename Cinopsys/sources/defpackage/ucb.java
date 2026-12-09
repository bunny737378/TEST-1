package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ucb implements vcb {
    public final int a;
    public final vcb[] b;
    public final int c;

    public ucb(int i, vcb[] vcbVarArr, int i2) {
        this.a = i;
        this.b = vcbVarArr;
        this.c = i2;
    }

    public static ucb c(tcb tcbVar, int i, vcb vcbVar, int i2, int i3) {
        int i4 = (i >>> i3) & 31;
        int i5 = 1 << i4;
        int i6 = (i2 >>> i3) & 31;
        int i7 = 1 << i6;
        vcb vcbVar2 = tcbVar;
        vcb vcbVar3 = vcbVar;
        if (i5 == i7) {
            ucb ucbVarC = c(tcbVar, i, vcbVar, i2, i3 + 5);
            return new ucb(i5, new vcb[]{ucbVarC}, ucbVarC.c);
        }
        if (i4 > i6) {
            vcbVar3 = tcbVar;
            vcbVar2 = vcbVar;
        }
        return new ucb(i5 | i7, new vcb[]{vcbVar2, vcbVar3}, vcbVar3.size() + vcbVar2.size());
    }

    @Override // defpackage.vcb
    public final vcb a(Object obj, c2g c2gVar, int i, int i2) {
        int i3 = 1 << ((i >>> i2) & 31);
        int i4 = this.a;
        int iBitCount = Integer.bitCount((i3 - 1) & i4);
        int i5 = i4 & i3;
        int i6 = this.c;
        vcb[] vcbVarArr = this.b;
        if (i5 != 0) {
            vcb[] vcbVarArr2 = (vcb[]) Arrays.copyOf(vcbVarArr, vcbVarArr.length);
            vcb vcbVarA = vcbVarArr[iBitCount].a(obj, c2gVar, i, i2 + 5);
            vcbVarArr2[iBitCount] = vcbVarA;
            return new ucb(i4, vcbVarArr2, (vcbVarA.size() + i6) - vcbVarArr[iBitCount].size());
        }
        vcb[] vcbVarArr3 = new vcb[vcbVarArr.length + 1];
        System.arraycopy(vcbVarArr, 0, vcbVarArr3, 0, iBitCount);
        vcbVarArr3[iBitCount] = new tcb(obj, c2gVar, (byte) 1);
        System.arraycopy(vcbVarArr, iBitCount, vcbVarArr3, iBitCount + 1, vcbVarArr.length - iBitCount);
        return new ucb(i4 | i3, vcbVarArr3, i6 + 1);
    }

    @Override // defpackage.vcb
    public final Object b(int i, int i2, Object obj) {
        int i3 = 1 << ((i >>> i2) & 31);
        int i4 = this.a;
        if ((i4 & i3) == 0) {
            return null;
        }
        return this.b[Integer.bitCount(i4 & (i3 - 1))].b(i, i2 + 5, obj);
    }

    @Override // defpackage.vcb
    public final int size() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompressedIndex(");
        sb.append("bitmap=" + Integer.toBinaryString(this.a) + " ");
        for (vcb vcbVar : this.b) {
            sb.append(vcbVar);
            sb.append(" ");
        }
        sb.append(")");
        return sb.toString();
    }
}
