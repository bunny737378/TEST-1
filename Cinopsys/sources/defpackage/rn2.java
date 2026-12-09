package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rn2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Integer w;

    public /* synthetic */ rn2(String str, gt5 gt5Var, int i, Integer num, byte b) {
        this.q = b;
        this.t = str;
        this.u = gt5Var;
        this.v = i;
        this.w = num;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        final Integer num = this.w;
        final int i = this.v;
        final gt5 gt5Var = this.u;
        String str = this.t;
        boolean z = false;
        z = false;
        char c = 1;
        l8e l8eVar = (l8e) obj;
        switch (b) {
            case 0:
                l8eVar.getClass();
                j8e.j(l8eVar, str);
                if (gt5Var != null) {
                    j8e.s(l8eVar, num != null && i == num.intValue());
                    final byte b2 = z ? (byte) 1 : (byte) 0;
                    j8e.e(l8eVar, null, new et5() { // from class: tn2
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b3 = b2;
                            Integer num2 = num;
                            int i2 = i;
                            gt5 gt5Var2 = gt5Var;
                            switch (b3) {
                                case 0:
                                    gt5Var2.j((num2 == null || i2 != num2.intValue()) ? Integer.valueOf(i2) : null);
                                    break;
                                default:
                                    gt5Var2.j((num2 == null || i2 != num2.intValue()) ? Integer.valueOf(i2) : null);
                                    break;
                            }
                            return Boolean.TRUE;
                        }
                    });
                }
                break;
            default:
                l8eVar.getClass();
                j8e.j(l8eVar, str);
                if (gt5Var != null) {
                    if (num != null && i == num.intValue()) {
                        z = true;
                    }
                    j8e.s(l8eVar, z);
                    final char c2 = c == true ? 1 : 0;
                    j8e.e(l8eVar, null, new et5() { // from class: tn2
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b3 = c2;
                            Integer num2 = num;
                            int i2 = i;
                            gt5 gt5Var2 = gt5Var;
                            switch (b3) {
                                case 0:
                                    gt5Var2.j((num2 == null || i2 != num2.intValue()) ? Integer.valueOf(i2) : null);
                                    break;
                                default:
                                    gt5Var2.j((num2 == null || i2 != num2.intValue()) ? Integer.valueOf(i2) : null);
                                    break;
                            }
                            return Boolean.TRUE;
                        }
                    });
                }
                break;
        }
        return woiVar;
    }
}
