package j$.time.temporal;

import j$.time.DayOfWeek;
import j$.time.LocalDate;
import j$.time.chrono.Chronology;
import j$.time.format.b0;
import j$.time.format.c0;
import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f implements TemporalField {
    public static final f DAY_OF_QUARTER;
    public static final f QUARTER_OF_YEAR;
    public static final f WEEK_BASED_YEAR;
    public static final f WEEK_OF_WEEK_BASED_YEAR;
    public static final int[] a;
    public static final /* synthetic */ f[] b;

    static {
        f fVar = new f() { // from class: j$.time.temporal.b
            @Override // j$.time.temporal.TemporalField
            public final p B(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new o("Unsupported field: DayOfQuarter");
                }
                long j = temporalAccessor.j(f.QUARTER_OF_YEAR);
                if (j == 1) {
                    return j$.time.chrono.p.d.V(temporalAccessor.j(ChronoField.YEAR)) ? p.f(1L, 91L) : p.f(1L, 90L);
                }
                if (j == 2) {
                    return p.f(1L, 91L);
                }
                return (j == 3 || j == 4) ? p.f(1L, 92L) : range();
            }

            @Override // j$.time.temporal.TemporalField
            public final TemporalAccessor H(Map map, b0 b0Var, c0 c0Var) {
                LocalDate localDateOf;
                long jSubtractExact;
                ChronoField chronoField = ChronoField.YEAR;
                HashMap map2 = (HashMap) map;
                Long l = (Long) map2.get(chronoField);
                TemporalField temporalField = f.QUARTER_OF_YEAR;
                Long l2 = (Long) map2.get(temporalField);
                if (l != null && l2 != null) {
                    int iA = chronoField.b.a(l.longValue(), chronoField);
                    long jLongValue = ((Long) map2.get(f.DAY_OF_QUARTER)).longValue();
                    f fVar2 = h.a;
                    if (Chronology.r(b0Var).equals(j$.time.chrono.p.d)) {
                        if (c0Var == c0.LENIENT) {
                            localDateOf = LocalDate.of(iA, 1, 1).plusMonths(Math.multiplyExact(Math.subtractExact(l2.longValue(), 1L), 3L));
                            jSubtractExact = Math.subtractExact(jLongValue, 1L);
                        } else {
                            localDateOf = LocalDate.of(iA, ((temporalField.range().a(l2.longValue(), temporalField) - 1) * 3) + 1, 1);
                            if (jLongValue < 1 || jLongValue > 90) {
                                if (c0Var == c0.STRICT) {
                                    B(localDateOf).b(jLongValue, this);
                                } else {
                                    range().b(jLongValue, this);
                                }
                            }
                            jSubtractExact = jLongValue - 1;
                        }
                        map2.remove(this);
                        map2.remove(chronoField);
                        map2.remove(temporalField);
                        return localDateOf.plusDays(jSubtractExact);
                    }
                    j$.time.h.a("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // j$.time.temporal.TemporalField
            public final long O(TemporalAccessor temporalAccessor) {
                if (!s(temporalAccessor)) {
                    throw new o("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.h(ChronoField.DAY_OF_YEAR) - f.a[((temporalAccessor.h(ChronoField.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.p.d.V(temporalAccessor.j(ChronoField.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal U(Temporal temporal, long j) {
                long jO = O(temporal);
                range().b(j, this);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return temporal.a((j - jO) + temporal.j(chronoField), chronoField);
            }

            @Override // j$.time.temporal.TemporalField
            public final p range() {
                return p.g(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean s(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(ChronoField.DAY_OF_YEAR) || !temporalAccessor.i(ChronoField.MONTH_OF_YEAR) || !temporalAccessor.i(ChronoField.YEAR)) {
                    return false;
                }
                f fVar2 = h.a;
                return Chronology.r(temporalAccessor).equals(j$.time.chrono.p.d);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = fVar;
        f fVar2 = new f() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.TemporalField
            public final p B(TemporalAccessor temporalAccessor) {
                if (s(temporalAccessor)) {
                    return range();
                }
                throw new o("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final long O(TemporalAccessor temporalAccessor) {
                if (s(temporalAccessor)) {
                    return (temporalAccessor.j(ChronoField.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new o("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal U(Temporal temporal, long j) {
                long jO = O(temporal);
                range().b(j, this);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return temporal.a(((j - jO) * 3) + temporal.j(chronoField), chronoField);
            }

            @Override // j$.time.temporal.TemporalField
            public final p range() {
                return p.f(1L, 4L);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean s(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(ChronoField.MONTH_OF_YEAR)) {
                    return false;
                }
                f fVar3 = h.a;
                return Chronology.r(temporalAccessor).equals(j$.time.chrono.p.d);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = fVar2;
        f fVar3 = new f() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.TemporalField
            public final p B(TemporalAccessor temporalAccessor) {
                if (s(temporalAccessor)) {
                    return p.f(1L, f.Z(f.Y(LocalDate.H(temporalAccessor))));
                }
                throw new o("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final TemporalAccessor H(Map map, b0 b0Var, c0 c0Var) {
                LocalDate localDateA;
                long j;
                TemporalField temporalField = f.WEEK_BASED_YEAR;
                HashMap map2 = (HashMap) map;
                Long l = (Long) map2.get(temporalField);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                Long l2 = (Long) map2.get(chronoField);
                if (l != null && l2 != null) {
                    int iA = temporalField.range().a(l.longValue(), temporalField);
                    long jLongValue = ((Long) map2.get(f.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                    f fVar4 = h.a;
                    if (Chronology.r(b0Var).equals(j$.time.chrono.p.d)) {
                        LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                        if (c0Var == c0.LENIENT) {
                            long jLongValue2 = l2.longValue();
                            if (jLongValue2 > 7) {
                                long j2 = jLongValue2 - 1;
                                localDateOf = localDateOf.e0(j2 / 7);
                                j = j2 % 7;
                            } else {
                                if (jLongValue2 < 1) {
                                    localDateOf = localDateOf.e0(Math.subtractExact(jLongValue2, 7L) / 7);
                                    j = (jLongValue2 + 6) % 7;
                                }
                                localDateA = localDateOf.e0(Math.subtractExact(jLongValue, 1L)).a(jLongValue2, chronoField);
                            }
                            jLongValue2 = j + 1;
                            localDateA = localDateOf.e0(Math.subtractExact(jLongValue, 1L)).a(jLongValue2, chronoField);
                        } else {
                            int iA2 = chronoField.b.a(l2.longValue(), chronoField);
                            if (jLongValue < 1 || jLongValue > 52) {
                                if (c0Var == c0.STRICT) {
                                    p.f(1L, f.Z(f.Y(localDateOf))).b(jLongValue, this);
                                } else {
                                    range().b(jLongValue, this);
                                }
                            }
                            localDateA = localDateOf.e0(jLongValue - 1).a(iA2, chronoField);
                        }
                        map2.remove(this);
                        map2.remove(temporalField);
                        map2.remove(chronoField);
                        return localDateA;
                    }
                    j$.time.h.a("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // j$.time.temporal.TemporalField
            public final long O(TemporalAccessor temporalAccessor) {
                if (s(temporalAccessor)) {
                    return f.X(LocalDate.H(temporalAccessor));
                }
                throw new o("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal U(Temporal temporal, long j) {
                range().b(j, this);
                return temporal.b(Math.subtractExact(j, O(temporal)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.TemporalField
            public final p range() {
                return p.g(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean s(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(ChronoField.EPOCH_DAY)) {
                    return false;
                }
                f fVar4 = h.a;
                return Chronology.r(temporalAccessor).equals(j$.time.chrono.p.d);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = fVar3;
        f fVar4 = new f() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.TemporalField
            public final p B(TemporalAccessor temporalAccessor) {
                if (s(temporalAccessor)) {
                    return ChronoField.YEAR.b;
                }
                throw new o("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final long O(TemporalAccessor temporalAccessor) {
                if (s(temporalAccessor)) {
                    return f.Y(LocalDate.H(temporalAccessor));
                }
                throw new o("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.TemporalField
            public final Temporal U(Temporal temporal, long j) {
                if (!s(temporal)) {
                    throw new o("Unsupported field: WeekBasedYear");
                }
                int iA = ChronoField.YEAR.b.a(j, f.WEEK_BASED_YEAR);
                LocalDate localDateH = LocalDate.H(temporal);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                int iH = localDateH.h(chronoField);
                int iX = f.X(localDateH);
                if (iX == 53 && f.Z(iA) == 52) {
                    iX = 52;
                }
                LocalDate localDateOf = LocalDate.of(iA, 1, 4);
                return temporal.l(localDateOf.plusDays(((iX - 1) * 7) + (iH - localDateOf.h(chronoField))));
            }

            @Override // j$.time.temporal.TemporalField
            public final p range() {
                return ChronoField.YEAR.b;
            }

            @Override // j$.time.temporal.TemporalField
            public final boolean s(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(ChronoField.EPOCH_DAY)) {
                    return false;
                }
                f fVar5 = h.a;
                return Chronology.r(temporalAccessor).equals(j$.time.chrono.p.d);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = fVar4;
        b = new f[]{fVar, fVar2, fVar3, fVar4};
        a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static int X(LocalDate localDate) {
        int iOrdinal = localDate.getDayOfWeek().ordinal();
        int iU = localDate.U() - 1;
        int i = (3 - iOrdinal) + iU;
        int i2 = i - ((i / 7) * 7);
        int i3 = i2 - 3;
        if (i3 < -3) {
            i3 = i2 + 4;
        }
        if (iU < i3) {
            if (localDate.U() != 180) {
                localDate = LocalDate.c0(localDate.a, 180);
            }
            return (int) p.f(1L, Z(Y(localDate.f0(-1L)))).d;
        }
        int i4 = ((iU - i3) / 7) + 1;
        if (i4 != 53 || i3 == -3 || (i3 == -2 && localDate.y())) {
            return i4;
        }
        return 1;
    }

    public static int Y(LocalDate localDate) {
        int year = localDate.getYear();
        int iU = localDate.U();
        if (iU <= 3) {
            return iU - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
        }
        if (iU >= 363) {
            return ((iU - 363) - (localDate.y() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
        }
        return year;
    }

    public static int Z(int i) {
        LocalDate localDateOf = LocalDate.of(i, 1, 1);
        if (localDateOf.getDayOfWeek() != DayOfWeek.THURSDAY) {
            return (localDateOf.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateOf.y()) ? 53 : 52;
        }
        return 53;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) b.clone();
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }
}
