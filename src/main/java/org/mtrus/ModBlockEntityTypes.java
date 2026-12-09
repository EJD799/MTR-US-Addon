package org.mtrus;

import org.mtr.mapping.holder.Identifier;
import org.mtr.mapping.registry.BlockEntityTypeRegistryObject;
import org.mtrus.block.BlockPlatformLightEntity;
import org.mtrus.block.OBJBlockEntity;
import org.mtrus.block.OBJDoubleVerticalBlockEntity;
import org.mtrus.block.OBJTripleVerticalBlockEntity;
import org.mtrus.block.OBJFareGateEntity;
import org.mtrus.block.OBJTicketMachineEntity;
import org.mtrus.block.OBJBenchEntity;
import org.mtrus.block.OBJSignalLightEntity;
import org.mtrus.block.OBJPIDSEntity;
import org.mtrus.block.OBJVerticalPIDSEntity;
import org.mtrus.block.OBJTripleVerticalPIDSEntity;
import org.mtrus.block.BlockDCMetroStationNameWallEntity;
import org.mtrus.block.BlockDCMetroStationNameEntranceCeilingEntity;
import org.mtrus.block.BlockDCMetroPSDDoorEntity;
import org.mtrus.block.BlockDCMetroPSDGlassEntity;
import org.mtrus.block.BlockDCMetroFareGateEntity;
import org.mtrus.block.BlockDCMetroLCDPIDSEntity;
import org.mtrus.block.BlockDCMetroLEDPIDSEntity;
import org.mtrus.block.BlockDCMetroNewLEDPIDSEntity;
import org.mtrus.block.BlockDCMetroPSD2DoorEntity;
import org.mtrus.block.BlockDCMetroPSD2GlassEntity;
import org.mtrus.block.BlockDCMetroPlatformPoleEntity;
import org.mtrus.block.BlockDCMetroStationNamePoleEntity;
import org.mtrus.block.BlockDCMetroStationPoleEntity;
import org.mtrus.block.BlockDCMetrobusPIDSEntity;
import org.mtrus.block.BlockDCMetrobusSignEntity;
import org.mtrus.block.BlockDCMetrobusStationNameEntity;
import org.mtrus.block.BlockNYCSubwayStationNamePillarEntity;
import org.mtrus.block.BlockNYCSubwayStationNameWallEntity;
import org.mtrus.block.BlockNYCSubwayStationNameEntranceEntity;
import org.mtrus.block.BlockNYCSubwayStationNameTile1Entity;
import org.mtrus.block.BlockNYCSubwayStationNameTile2Entity;
import org.mtrus.block.BlockNYCSubwayEntrance1SignEntity;
import org.mtrus.block.BlockNYCSubwayEntrance2SignEntity;
import org.mtrus.block.BlockNYCSubwayEmergencyExitDoorEntity;

@SuppressWarnings({"unchecked"})
public final class ModBlockEntityTypes {

    public static BlockEntityTypeRegistryObject<BlockPlatformLightEntity> PLATFORM_LIGHT = null;
    public static BlockEntityTypeRegistryObject<OBJBlockEntity> OBJ_BLOCK = null;
    public static BlockEntityTypeRegistryObject<OBJDoubleVerticalBlockEntity> OBJ_DOUBLE_VERTICAL_BLOCK = null;
    public static BlockEntityTypeRegistryObject<OBJTripleVerticalBlockEntity> OBJ_TRIPLE_VERTICAL_BLOCK = null;
    public static BlockEntityTypeRegistryObject<OBJFareGateEntity> OBJ_FARE_GATE = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroFareGateEntity> DC_METRO_FARE_GATE = null;
    public static BlockEntityTypeRegistryObject<OBJTicketMachineEntity> OBJ_TICKET_MACHINE = null;
    public static BlockEntityTypeRegistryObject<OBJBenchEntity> OBJ_BENCH = null;
    public static BlockEntityTypeRegistryObject<OBJSignalLightEntity> OBJ_SIGNAL_LIGHT = null;
    public static BlockEntityTypeRegistryObject<OBJPIDSEntity> OBJ_PIDS = null;
    public static BlockEntityTypeRegistryObject<OBJVerticalPIDSEntity> OBJ_VERTICAL_PIDS = null;
    public static BlockEntityTypeRegistryObject<OBJTripleVerticalPIDSEntity> OBJ_TRIPLE_VERTICAL_PIDS = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroLEDPIDSEntity> DC_METRO_LED_PIDS = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroNewLEDPIDSEntity> DC_METRO_NEW_LED_PIDS = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroLCDPIDSEntity> DC_METRO_LCD_PIDS = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetrobusPIDSEntity> DC_METROBUS_PIDS = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroStationNameWallEntity> DC_METRO_STATION_NAME_WALL = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroStationNamePoleEntity> DC_METRO_STATION_NAME_POLE = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroStationNameEntranceCeilingEntity> DC_METRO_STATION_NAME_ENTRANCE_CEILING = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroStationPoleEntity> DC_METRO_STATION_POLE = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroPlatformPoleEntity> DC_METRO_PLATFORM_POLE = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroPSDDoorEntity> DC_METRO_PSD_DOOR = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroPSDGlassEntity> DC_METRO_PSD_GLASS = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroPSD2DoorEntity> DC_METRO_PSD_2_DOOR = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetroPSD2GlassEntity> DC_METRO_PSD_2_GLASS = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetrobusSignEntity> DC_METROBUS_SIGN = null;
    public static BlockEntityTypeRegistryObject<BlockDCMetrobusStationNameEntity> DC_METROBUS_STATION_NAME = null;
    public static BlockEntityTypeRegistryObject<BlockNYCSubwayStationNamePillarEntity> NYC_SUBWAY_STATION_NAME_PILLAR = null;
    public static BlockEntityTypeRegistryObject<BlockNYCSubwayStationNameWallEntity> NYC_SUBWAY_STATION_NAME_WALL = null;
    public static BlockEntityTypeRegistryObject<BlockNYCSubwayStationNameEntranceEntity> NYC_SUBWAY_STATION_NAME_ENTRANCE = null;
    public static BlockEntityTypeRegistryObject<BlockNYCSubwayStationNameTile1Entity> NYC_SUBWAY_STATION_NAME_TILE_1 = null;
    public static BlockEntityTypeRegistryObject<BlockNYCSubwayStationNameTile2Entity> NYC_SUBWAY_STATION_NAME_TILE_2 = null;
    public static BlockEntityTypeRegistryObject<BlockNYCSubwayEntrance1SignEntity> NYC_SUBWAY_ENTRANCE_1_SIGN = null;
    public static BlockEntityTypeRegistryObject<BlockNYCSubwayEntrance2SignEntity> NYC_SUBWAY_ENTRANCE_2_SIGN = null;
    public static BlockEntityTypeRegistryObject<BlockNYCSubwayEmergencyExitDoorEntity> NYC_SUBWAY_EMERGENCY_EXIT_DOOR = null;

    public static void registerBlockEntityTypes() {
        PLATFORM_LIGHT = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "platform_light"),
                BlockPlatformLightEntity::new,
                ModBlocks.PLATFORM_DC_LIGHT1::get,
                ModBlocks.PLATFORM_DC_LIGHT1_SLAB::get,
                ModBlocks.PLATFORM_DC_LIGHT1_INDENTED::get,
                ModBlocks.PLATFORM_DC_LIGHT2::get,
                ModBlocks.PLATFORM_DC_LIGHT2_SLAB::get,
                ModBlocks.PLATFORM_DC_LIGHT2_INDENTED::get,
                ModBlocks.PLATFORM_DC_LIGHT3::get,
                ModBlocks.PLATFORM_DC_LIGHT3_SLAB::get,
                ModBlocks.PLATFORM_DC_LIGHT3_INDENTED::get,
                ModBlocks.PLATFORM_DC_LIGHT4::get,
                ModBlocks.PLATFORM_DC_LIGHT4_SLAB::get,
                ModBlocks.PLATFORM_DC_LIGHT4_INDENTED::get
        );

        OBJ_BLOCK = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_block"),
                OBJBlockEntity::new,
                ModBlocks.DC_METRO_ARCH_A1::get,
                ModBlocks.DC_METRO_ARCH_A2::get,
                ModBlocks.DC_METRO_ARCH_A3::get,
                ModBlocks.DC_METRO_ARCH_A4::get,
                ModBlocks.DC_METRO_ARCH_A5::get,
                ModBlocks.DC_METRO_ARCH_A6::get,
                ModBlocks.DC_METRO_ARCH_A7::get,
                ModBlocks.DC_METRO_ARCH_A8::get,
                ModBlocks.DC_METRO_ARCH_A9::get,
                ModBlocks.DC_METRO_ARCH_A10::get,
                ModBlocks.DC_METRO_ARCH_A11::get,
                ModBlocks.DC_METRO_ARCH_A12::get,
                ModBlocks.DC_METRO_ARCH_A13::get,
                ModBlocks.DC_METRO_ARCH_CORNER::get,
                ModBlocks.DC_METRO_ARCH_B1::get,
                ModBlocks.DC_METRO_ARCH_B2::get,
                ModBlocks.DC_METRO_ARCH_B3::get,
                ModBlocks.DC_METRO_ARCH_B4::get,
                ModBlocks.DC_METRO_ARCH_B5::get,
                ModBlocks.DC_METRO_ARCH_B6::get,
                ModBlocks.DC_METRO_ARCH_B7::get,
                ModBlocks.DC_METRO_ARCH_B8::get,
                ModBlocks.DC_METRO_ARCH_B9::get,
                ModBlocks.DC_METRO_ARCH_B10::get,
                ModBlocks.DC_METRO_ARCH_B11::get,
                ModBlocks.DC_METRO_ARCH_B12::get,
                ModBlocks.DC_METRO_ARCH_B13::get,
                ModBlocks.DC_METRO_ARCH_B14::get,
                ModBlocks.DC_METRO_ARCH_C1::get,
                ModBlocks.DC_METRO_ARCH_C2::get,
                ModBlocks.DC_METRO_ARCH_C3::get,
                ModBlocks.DC_METRO_ARCH_C4::get,
                ModBlocks.DC_METRO_ARCH_C5::get,
                ModBlocks.DC_METRO_ARCH_C6::get,
                ModBlocks.DC_METRO_ARCH_C7::get,
                ModBlocks.DC_METRO_ARCH_C8::get,
                ModBlocks.DC_METRO_ARCH_C9::get,
                ModBlocks.DC_METRO_ARCH_C10::get,
                ModBlocks.DC_METRO_ARCH_C11::get,
                ModBlocks.DC_METRO_ARCH_C12::get,
                ModBlocks.DC_METRO_ARCH_C13::get,
                ModBlocks.DC_METRO_ARCH_C14::get,
                ModBlocks.DC_METRO_ROOF_D1::get,
                ModBlocks.DC_METRO_ROOF_D1P::get,
                ModBlocks.DC_METRO_ROOF_D1S::get,
                ModBlocks.DC_METRO_ROOF_D1L::get,
                ModBlocks.DC_METRO_ROOF_D2::get,
                ModBlocks.DC_METRO_ROOF_D2L::get,
                ModBlocks.DC_METRO_ROOF_D3::get,
                ModBlocks.DC_METRO_ROOF_D4::get,
                ModBlocks.DC_METRO_ROOF_D5::get,
                ModBlocks.DC_METRO_ROOF_D6::get,
                ModBlocks.DC_METRO_ROOF_D7::get,
                ModBlocks.DC_METRO_ROOF_E1::get,
                ModBlocks.DC_METRO_ROOF_E2::get,
                ModBlocks.DC_METRO_ROOF_E3::get,
                ModBlocks.DC_METRO_ROOF_E4::get,
                ModBlocks.DC_METRO_ROOF_E5::get,
                ModBlocks.DC_METRO_ROOF_E6::get,
                ModBlocks.DC_METRO_ROOF_E7::get,
                ModBlocks.DC_METRO_ROOF_E1B::get,
                ModBlocks.DC_METRO_ROOF_E2B::get,
                ModBlocks.DC_METRO_ROOF_E3B::get,
                ModBlocks.DC_METRO_ROOF_E4B::get,
                ModBlocks.DC_METRO_ROOF_E5B::get,
                ModBlocks.DC_METRO_ROOF_E6B::get,
                ModBlocks.DC_METRO_ROOF_E7B::get,
                ModBlocks.DC_METRO_ROOF_E_PILLAR_LIGHT::get,
                ModBlocks.DC_METRO_ROOF_F1::get,
                ModBlocks.DC_METRO_ROOF_F1E::get,
                ModBlocks.DC_METRO_ROOF_F2::get,
                ModBlocks.DC_METRO_ROOF_F2E::get,
                ModBlocks.DC_METRO_ROOF_F3::get,
                ModBlocks.DC_METRO_ROOF_F3L::get,
                ModBlocks.DC_METRO_ROOF_F4::get,
                ModBlocks.DC_METRO_ROOF_F5::get,
                ModBlocks.DC_METRO_ROOF_F6::get,
                ModBlocks.DC_METRO_ROOF_F7::get,
                ModBlocks.DC_METRO_ROOF_G1::get,
                ModBlocks.DC_METRO_ROOF_G2::get,
                ModBlocks.DC_METRO_ROOF_G3::get,
                ModBlocks.DC_METRO_ROOF_G4::get,
                ModBlocks.DC_METRO_ROOF_G5::get,
                ModBlocks.DC_METRO_ROOF_G6::get,
                ModBlocks.DC_METRO_ROOF_G7::get,
                ModBlocks.DC_METRO_ROOF_G3L::get,
                ModBlocks.DC_METRO_ROOF_G1E::get,
                ModBlocks.DC_METRO_ROOF_G2E::get,
                ModBlocks.DC_METRO_ROOF_G2F::get,
                ModBlocks.DC_METRO_ROOF_G1B::get,
                ModBlocks.DC_METRO_ROOF_G2B::get,
                ModBlocks.DC_METRO_ROOF_G3B::get,
                ModBlocks.DC_METRO_ROOF_H1::get,
                ModBlocks.DC_METRO_ROOF_H2::get,
                ModBlocks.DC_METRO_ROOF_I1::get,
                ModBlocks.DC_METRO_ROOF_I2::get,
                ModBlocks.DC_METRO_ROOF_I3::get,
                ModBlocks.DC_METRO_ROOF_I4::get,
                ModBlocks.DC_METRO_ROOF_I5::get,
                ModBlocks.DC_METRO_ROOF_I6::get,
                ModBlocks.DC_METRO_ROOF_I7::get,
                ModBlocks.DC_METRO_ROOF_I1B::get,
                ModBlocks.DC_METRO_ROOF_I2B::get,
                ModBlocks.DC_METRO_ROOF_I3B::get,
                ModBlocks.DC_METRO_ROOF_I4B::get,
                ModBlocks.DC_METRO_ROOF_I5B::get,
                ModBlocks.DC_METRO_ROOF_I6B::get,
                ModBlocks.DC_METRO_ROOF_I7B::get,
                ModBlocks.DC_METRO_ROOF_I1S::get,
                ModBlocks.DC_METRO_ROOF_I2S::get,
                ModBlocks.DC_METRO_ROOF_I3L::get,
                ModBlocks.DC_METRO_ROOF_I3E::get,
                ModBlocks.DC_METRO_ROOF_J3::get,
                ModBlocks.DC_METRO_ROOF_J3L::get,
                ModBlocks.DC_METRO_ROOF_J4::get,
                ModBlocks.DC_METRO_ROOF_J5::get,
                ModBlocks.DC_METRO_ROOF_J6::get,
                ModBlocks.DC_METRO_ROOF_J7::get,
                ModBlocks.DC_METRO_ROOF_J8::get,
                ModBlocks.DC_METRO_ROOF_J9::get,
                ModBlocks.DC_METRO_ROOF_J10::get,
                ModBlocks.DC_METRO_ROOF_J4B::get,
                ModBlocks.DC_METRO_ROOF_J5B::get,
                ModBlocks.DC_METRO_ROOF_J6B::get,
                ModBlocks.DC_METRO_ROOF_J7B::get,
                ModBlocks.DC_METRO_ROOF_J8B::get,
                ModBlocks.DC_METRO_ROOF_J9B::get,
                ModBlocks.DC_METRO_ROOF_J10B::get,
                ModBlocks.DC_METRO_ROOF_J12::get,
                ModBlocks.DC_METRO_ROOF_J13::get,
                ModBlocks.DC_METRO_ROOF_J14::get,
                ModBlocks.DC_METRO_ROOF_J_LIGHT_POLE_2::get,
                ModBlocks.DC_METRO_ROOF_K1::get,
                ModBlocks.DC_METRO_ROOF_K1L::get,
                ModBlocks.DC_METRO_ROOF_K2::get,
                ModBlocks.DC_METRO_ROOF_K3::get,
                ModBlocks.DC_METRO_ROOF_K4::get,
                ModBlocks.DC_METRO_ROOF_K5::get,
                ModBlocks.DC_METRO_ROOF_L1::get,
                ModBlocks.DC_METRO_ROOF_L2::get,
                ModBlocks.DC_METRO_ROOF_L3::get,
                ModBlocks.DC_METRO_ROOF_L1B::get,
                ModBlocks.DC_METRO_ROOF_L2B::get,
                ModBlocks.DC_METRO_ROOF_L3B::get,
                ModBlocks.DC_METRO_ROOF_L1L::get,
                ModBlocks.DC_METRO_ROOF_L_PILLAR::get,
                ModBlocks.DC_METRO_ROOF_M1::get,
                ModBlocks.DC_METRO_ROOF_M2::get,
                ModBlocks.DC_METRO_ROOF_M2L::get,
                ModBlocks.DC_METRO_ROOF_N1::get,
                ModBlocks.DC_METRO_ROOF_N2::get,
                ModBlocks.DC_METRO_ROOF_N3::get,
                ModBlocks.DC_METRO_ROOF_N4::get,
                ModBlocks.DC_METRO_ROOF_O1::get,
                ModBlocks.DC_METRO_ROOF_O2::get,
                ModBlocks.DC_METRO_ROOF_O3::get,
                ModBlocks.DC_METRO_ROOF_O3L::get,
                ModBlocks.DC_METRO_ROOF_O4::get,
                ModBlocks.DC_METRO_ROOF_O5::get,
                ModBlocks.DC_METRO_ROOF_O6::get,
                ModBlocks.DC_METRO_ROOF_O7::get,
                ModBlocks.DC_METRO_ROOF_O8::get,
                ModBlocks.DC_METRO_ROOF_O9::get,
                ModBlocks.DC_METRO_ROOF_O10::get,
                ModBlocks.DC_METRO_ROOF_O11::get,
                ModBlocks.DC_METRO_ROOF_O12::get,
                ModBlocks.DC_METRO_ROOF_O13::get,
                ModBlocks.DC_METRO_ROOF_O14::get,
                ModBlocks.DC_METRO_ROOF_O15::get,
                ModBlocks.DC_METRO_ROOF_O_PILLAR::get,
                ModBlocks.DC_METRO_ROOF_O_PILLAR_2::get,
                ModBlocks.DC_METRO_ROOF_P2::get,
                ModBlocks.DC_METRO_ROOF_P3::get,
                ModBlocks.DC_METRO_ROOF_P4::get,
                ModBlocks.DC_METRO_ROOF_P5::get,
                ModBlocks.DC_METRO_ROOF_P6::get,
                ModBlocks.DC_METRO_ROOF_P7::get,
                ModBlocks.DC_METRO_ROOF_P8::get,
                ModBlocks.DC_METRO_ROOF_P9::get,
                ModBlocks.DC_METRO_ROOF_P10::get,
                ModBlocks.DC_METRO_ROOF_P11::get,
                ModBlocks.DC_METRO_ROOF_P12::get,
                ModBlocks.DC_METRO_ROOF_P13::get,
                ModBlocks.DC_METRO_ROOF_P14::get,
                ModBlocks.DC_METRO_ROOF_P1B::get,
                ModBlocks.DC_METRO_ROOF_P2B::get,
                ModBlocks.DC_METRO_ROOF_P3B::get,
                ModBlocks.DC_METRO_ROOF_P4B::get,
                ModBlocks.DC_METRO_ROOF_P5B::get,
                ModBlocks.DC_METRO_ROOF_P6B::get,
                ModBlocks.DC_METRO_ROOF_P7B::get,
                ModBlocks.DC_METRO_ROOF_P8B::get,
                ModBlocks.DC_METRO_ROOF_P9B::get,
                ModBlocks.DC_METRO_ROOF_P10B::get,
                ModBlocks.DC_METRO_ROOF_P11B::get,
                ModBlocks.DC_METRO_ROOF_P12B::get,
                ModBlocks.DC_METRO_ROOF_P13B::get,
                ModBlocks.DC_METRO_ROOF_P14B::get,
                ModBlocks.DC_METRO_ROOF_P2S::get,
                ModBlocks.DC_METRO_ROOF_P3S::get,
                ModBlocks.DC_METRO_ROOF_P4S::get,
                ModBlocks.DC_METRO_ROOF_P5S::get,
                ModBlocks.DC_METRO_ROOF_P6S::get,
                ModBlocks.DC_METRO_ROOF_P7S::get,
                ModBlocks.DC_METRO_ROOF_P8S::get,
                ModBlocks.DC_METRO_ROOF_P9S::get,
                ModBlocks.DC_METRO_ROOF_P10S::get,
                ModBlocks.DC_METRO_ROOF_P11S::get,
                ModBlocks.DC_METRO_ROOF_P12S::get,
                ModBlocks.DC_METRO_ROOF_P13S::get,
                ModBlocks.DC_METRO_ROOF_P14S::get,
                ModBlocks.DC_METRO_ROOF_P2SB::get,
                ModBlocks.DC_METRO_ROOF_P3SB::get,
                ModBlocks.DC_METRO_ROOF_P4SB::get,
                ModBlocks.DC_METRO_ROOF_P5SB::get,
                ModBlocks.DC_METRO_ROOF_P6SB::get,
                ModBlocks.DC_METRO_ROOF_P7SB::get,
                ModBlocks.DC_METRO_ROOF_P8SB::get,
                ModBlocks.DC_METRO_ROOF_P9SB::get,
                ModBlocks.DC_METRO_ROOF_P10SB::get,
                ModBlocks.DC_METRO_ROOF_P11SB::get,
                ModBlocks.DC_METRO_ROOF_P12SB::get,
                ModBlocks.DC_METRO_ROOF_P13SB::get,
                ModBlocks.DC_METRO_ROOF_P14SB::get,
                ModBlocks.DC_METRO_ROOF_P2SF::get,
                ModBlocks.DC_METRO_ROOF_P3SF::get,
                ModBlocks.DC_METRO_ROOF_P4SF::get,
                ModBlocks.DC_METRO_ROOF_P5SF::get,
                ModBlocks.DC_METRO_ROOF_P6SF::get,
                ModBlocks.DC_METRO_ROOF_P7SF::get,
                ModBlocks.DC_METRO_ROOF_P8SF::get,
                ModBlocks.DC_METRO_ROOF_P9SF::get,
                ModBlocks.DC_METRO_ROOF_P10SF::get,
                ModBlocks.DC_METRO_ROOF_P11SF::get,
                ModBlocks.DC_METRO_ROOF_P12SF::get,
                ModBlocks.DC_METRO_ROOF_P13SF::get,
                ModBlocks.DC_METRO_ROOF_P14SF::get,
                ModBlocks.DC_METRO_ROOF_P2SBF::get,
                ModBlocks.DC_METRO_ROOF_P3SBF::get,
                ModBlocks.DC_METRO_ROOF_P4SBF::get,
                ModBlocks.DC_METRO_ROOF_P5SBF::get,
                ModBlocks.DC_METRO_ROOF_P6SBF::get,
                ModBlocks.DC_METRO_ROOF_P7SBF::get,
                ModBlocks.DC_METRO_ROOF_P8SBF::get,
                ModBlocks.DC_METRO_ROOF_P9SBF::get,
                ModBlocks.DC_METRO_ROOF_P10SBF::get,
                ModBlocks.DC_METRO_ROOF_P11SBF::get,
                ModBlocks.DC_METRO_ROOF_P12SBF::get,
                ModBlocks.DC_METRO_ROOF_P13SBF::get,
                ModBlocks.DC_METRO_ROOF_P14SBF::get,
                ModBlocks.DC_METRO_ROOF_P_PILLAR::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_FENCE::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_PILLAR::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_1::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_2A::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_2B::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_2C::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_2D::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_3A::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_3B::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_3C::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_3D::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_4A::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_4B::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_4C::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_4D::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_5A::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_5B::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_5C::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_5D::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_6A::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_6B::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_6C::get,
                ModBlocks.DC_METRO_ROOF_P_MEZZANINE_6D::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_1::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_2::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_3::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_4::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_5::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_6::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_7::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_8::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_9::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_10::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_11::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_12::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_13::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_14::get,
                ModBlocks.DC_METRO_ROOF_P_WALL_15::get,
                ModBlocks.DC_METRO_FENCE_000::get,
                ModBlocks.DC_METRO_FENCE_001::get,
                ModBlocks.DC_METRO_FENCE_002::get,
                ModBlocks.DC_METRO_FENCE_003::get,
                ModBlocks.DC_METRO_FENCE_010::get,
                ModBlocks.DC_METRO_FENCE_011::get,
                ModBlocks.DC_METRO_FENCE_012::get,
                ModBlocks.DC_METRO_FENCE_013::get,
                ModBlocks.DC_METRO_FENCE_100::get,
                ModBlocks.DC_METRO_FENCE_110::get,
                ModBlocks.DC_METRO_FENCE_200::get,
                ModBlocks.DC_METRO_FENCE_210::get,
                ModBlocks.DC_METRO_PLATFORM_POLE_LIGHT_2::get,
                ModBlocks.DC_METRO_PLATFORM_POLE_LIGHT_2_D::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_1_POLE::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_1R::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_1W::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_2R::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_2W::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_3R::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_3W::get,
                ModBlocks.DC_METRO_MEZZANINE_1::get,
                ModBlocks.DC_METRO_MEZZANINE_1L::get,
                ModBlocks.DC_METRO_MEZZANINE_2A::get,
                ModBlocks.DC_METRO_MEZZANINE_2B::get,
                ModBlocks.DC_METRO_MEZZANINE_2C::get,
                ModBlocks.DC_METRO_MEZZANINE_2D::get,
                ModBlocks.DC_METRO_MEZZANINE_3A::get,
                ModBlocks.DC_METRO_MEZZANINE_3B::get,
                ModBlocks.DC_METRO_MEZZANINE_3C::get,
                ModBlocks.DC_METRO_MEZZANINE_3D::get,
                ModBlocks.DC_METRO_MEZZANINE_4A::get,
                ModBlocks.DC_METRO_MEZZANINE_4B::get,
                ModBlocks.DC_METRO_MEZZANINE_4C::get,
                ModBlocks.DC_METRO_MEZZANINE_4D::get,
                ModBlocks.DC_METRO_MEZZANINE_LIGHT_1::get,
                ModBlocks.DC_METRO_MEZZANINE_LIGHT_2::get,
                ModBlocks.DC_METRO_ENTRANCE_CEILING_1::get,
                ModBlocks.DC_METRO_ENTRANCE_CEILING_2::get,
                ModBlocks.DC_METRO_ENTRANCE_CANOPY::get,
                ModBlocks.DC_METRO_PEDESTRIAN_BRIDGE_1::get,
                ModBlocks.DC_METRO_PEDESTRIAN_BRIDGE_2::get,
                ModBlocks.DC_METRO_PEDESTRIAN_BRIDGE_3::get,
                ModBlocks.DC_METRO_PEDESTRIAN_BRIDGE_4::get,
                ModBlocks.DC_METROBUS_WALL_1::get,
                ModBlocks.DC_METROBUS_WALL_2::get,
                ModBlocks.DC_METROBUS_WALL_3::get,
                ModBlocks.DC_METROBUS_WALL_1B::get,
                ModBlocks.DC_METROBUS_WALL_2B::get,
                ModBlocks.DC_METROBUS_WALL_3B::get,
                ModBlocks.DC_METROBUS_WALL_1M::get,
                ModBlocks.DC_METROBUS_ROOF_1::get,
                ModBlocks.DC_METROBUS_ROOF_2::get,
                ModBlocks.DC_METROBUS_ROOF_3::get,
                ModBlocks.DC_METROBUS_ROOF_4::get,
                ModBlocks.DC_METROBUS_ROOF_1E::get,
                ModBlocks.DC_METROBUS_ROOF_2E::get,
                ModBlocks.DC_METROBUS_ROOF_3E::get,
                ModBlocks.DC_METROBUS_ROOF_4E::get,
                ModBlocks.DC_METROBUS_ROOF_1F::get,
                ModBlocks.DC_METROBUS_ROOF_2F::get,
                ModBlocks.DC_METROBUS_ROOF_3F::get,
                ModBlocks.DC_METROBUS_ROOF_4F::get,
                ModBlocks.DC_METROBUS_ROOF_4L::get,
                ModBlocks.NYC_SUBWAY_CEILING_SUPPORT::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_1A::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_1B::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_1C::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_2A::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_2B::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_2C::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_3A::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_3B::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_3C::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_4A::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_4B::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_BARRIER_4C::get,
                ModBlocks.NYC_SUBWAY_PLATFORM_LIGHT::get,
                ModBlocks.NYC_SUBWAY_TRACK_POLE_1::get,
                ModBlocks.NYC_SUBWAY_TRACK_POLE_2::get,
                ModBlocks.NYC_SUBWAY_TRACK_POLE_3::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_1_POLE::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_1R::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_1G::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_1Y::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_2R::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_2G::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_2Y::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_3R::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_3G::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_3Y::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_FENCE_1::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_FENCE_2::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_FENCE_3::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_FENCE_4::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_1G::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_1R::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_1Y::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_2G::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_2R::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_2Y::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_3G::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_3R::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_3Y::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_GLOBE_LIGHT_4::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_FENCE_1::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_FENCE_2::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_FENCE_3::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_POLE::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_ROOF_1::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_ROOF_2::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_ROOF_3::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_ROOF_4::get,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_ROOF_5::get,
                ModBlocks.NYC_SUBWAY_TICKETING_AREA_FENCE_1::get,
                ModBlocks.NYC_SUBWAY_TICKETING_AREA_FENCE_2::get,
                ModBlocks.NYC_SUBWAY_ROOF_A1::get,
                ModBlocks.NYC_SUBWAY_ROOF_A2::get,
                ModBlocks.NYC_SUBWAY_ROOF_A3::get,
                ModBlocks.NYC_SUBWAY_ROOF_A4::get,
                ModBlocks.NYC_SUBWAY_ROOF_A5::get,
                ModBlocks.NYC_SUBWAY_ROOF_A1B::get,
                ModBlocks.NYC_SUBWAY_ROOF_A2B::get,
                ModBlocks.NYC_SUBWAY_ROOF_A3B::get,
                ModBlocks.NYC_SUBWAY_ROOF_A4B::get,
                ModBlocks.NYC_SUBWAY_ROOF_A5B::get,
                ModBlocks.NYC_SUBWAY_ROOF_A_WALL_1::get,
                ModBlocks.NYC_SUBWAY_ROOF_A_WALL_2::get,
                ModBlocks.NYC_SUBWAY_ROOF_A_WALL_3::get,
                ModBlocks.NYC_SUBWAY_ROOF_A_WALL_4::get,
                ModBlocks.NYC_SUBWAY_ROOF_A_WALL_5::get
        );

        OBJ_DOUBLE_VERTICAL_BLOCK = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_double_vertical_block"),
                OBJDoubleVerticalBlockEntity::new,
                ModBlocks.DC_METRO_TRASH_CAN::get,
                ModBlocks.DC_METRO_PLATFORM_END_FENCE::get,
                ModBlocks.NYC_SUBWAY_HELP_POINT_2::get
        );

        OBJ_TRIPLE_VERTICAL_BLOCK = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_triple_vertical_block"),
                OBJTripleVerticalBlockEntity::new,
                ModBlocks.NYC_SUBWAY_HELP_POINT::get
        );

        OBJ_FARE_GATE = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_fare_gate"),
                OBJFareGateEntity::new,
                ModBlocks.DC_METRO_FARE_GATE_1_ENTRANCE::get,
                ModBlocks.DC_METRO_FARE_GATE_1_EXIT::get,
                ModBlocks.DC_METRO_FARE_GATE_1_TWOWAY::get,
                ModBlocks.DC_METRO_FARE_GATE_2_ENTRANCE::get,
                ModBlocks.DC_METRO_FARE_GATE_2_EXIT::get,
                ModBlocks.DC_METRO_FARE_GATE_2_TWOWAY::get,
                ModBlocks.DC_METRO_FARE_GATE_3_ENTRANCE::get,
                ModBlocks.DC_METRO_FARE_GATE_3_EXIT::get,
                ModBlocks.DC_METRO_FARE_GATE_3_TWOWAY::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_1_ENTRANCE::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_1_EXIT::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_1_TWOWAY::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_2_ENTRANCE::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_2_EXIT::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_2_TWOWAY::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_3_ENTRANCE::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_3_EXIT::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_3_TWOWAY::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_4_ENTRANCE::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_4_EXIT::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_4_TWOWAY::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_5_ENTRANCE::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_5_EXIT::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_5_TWOWAY::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_6_ENTRANCE::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_6_EXIT::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_6_TWOWAY::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_7_ENTRANCE::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_7_EXIT::get,
                ModBlocks.NYC_SUBWAY_FARE_GATE_7_TWOWAY::get
        );

        // Keep old DC Metro fare gate entity for migration

        DC_METRO_FARE_GATE = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_fare_gate"),
                BlockDCMetroFareGateEntity::new,
                ModBlocks.DC_METRO_FARE_GATE_1_ENTRANCE::get,
                ModBlocks.DC_METRO_FARE_GATE_1_EXIT::get,
                ModBlocks.DC_METRO_FARE_GATE_2_ENTRANCE::get,
                ModBlocks.DC_METRO_FARE_GATE_2_EXIT::get
        );

        OBJ_TICKET_MACHINE = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_ticket_machine"),
                OBJTicketMachineEntity::new,
                ModBlocks.DC_METRO_TICKET_MACHINE::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_1::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_2::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_3::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_4::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_5::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_6::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_7::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_8::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_9::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_10::get,
                ModBlocks.NYC_SUBWAY_TICKET_MACHINE_11::get
        );

        OBJ_BENCH = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_bench"),
                OBJBenchEntity::new,
                ModBlocks.DC_METRO_BENCH_1::get,
                ModBlocks.DC_METRO_BENCH_2::get,
                ModBlocks.DC_METRO_BENCH_3::get,
                ModBlocks.DC_METRO_BENCH_4::get,
                ModBlocks.DC_METRO_BENCH_5::get,
                ModBlocks.DC_METROBUS_BENCH_1::get,
                ModBlocks.DC_METROBUS_BENCH_2::get,
                ModBlocks.DC_METROBUS_BENCH_3::get,
                ModBlocks.NYC_SUBWAY_BENCH_1A::get,
                ModBlocks.NYC_SUBWAY_BENCH_1B::get,
                ModBlocks.NYC_SUBWAY_BENCH_1C::get,
                ModBlocks.NYC_SUBWAY_BENCH_2A::get,
                ModBlocks.NYC_SUBWAY_BENCH_2B::get,
                ModBlocks.NYC_SUBWAY_BENCH_2C::get,
                ModBlocks.NYC_SUBWAY_BENCH_3A::get,
                ModBlocks.NYC_SUBWAY_BENCH_3B::get,
                ModBlocks.NYC_SUBWAY_BENCH_3C::get,
                ModBlocks.NYC_SUBWAY_BENCH_4A::get,
                ModBlocks.NYC_SUBWAY_BENCH_4B::get,
                ModBlocks.NYC_SUBWAY_BENCH_4C::get
        );

        OBJ_SIGNAL_LIGHT = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_signal_light"),
                (pos, state) -> new OBJSignalLightEntity(OBJ_SIGNAL_LIGHT.get(), false, pos, state),
                ModBlocks.DC_METRO_SIGNAL_LIGHT_1::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_2::get,
                ModBlocks.DC_METRO_SIGNAL_LIGHT_3::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_1::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_2::get,
                ModBlocks.NYC_SUBWAY_SIGNAL_LIGHT_3::get
        );

        OBJ_PIDS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_pids"),
                (pos, state) -> new OBJPIDSEntity(pos, state),
                ModBlocks.DC_METRO_LED_PIDS::get,
                ModBlocks.DC_METRO_NEW_LED_PIDS::get,
                ModBlocks.DC_METRO_LCD_PIDS::get,
                ModBlocks.DC_METROBUS_PIDS::get,
                ModBlocks.NYC_SUBWAY_LCD_PIDS::get,
                ModBlocks.NYC_SUBWAY_LED_PIDS::get
        );

        OBJ_VERTICAL_PIDS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_vertical_pids"),
                (pos, state) -> new OBJVerticalPIDSEntity(pos, state),
                ModBlocks.DC_METRO_VERTICAL_PIDS_WALL::get,
                ModBlocks.NYC_SUBWAY_VERTICAL_PIDS_WALL::get,
                ModBlocks.NYC_SUBWAY_VERTICAL_PIDS_FLOOR::get,
                ModBlocks.NYC_SUBWAY_VERTICAL_PIDS_FLOOR2::get
        );

        OBJ_TRIPLE_VERTICAL_PIDS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "obj_triple_vertical_pids"),
                (pos, state) -> new OBJTripleVerticalPIDSEntity(pos, state),
                ModBlocks.DC_METRO_VERTICAL_PIDS_FLOOR::get,
                ModBlocks.DC_METRO_VERTICAL_PIDS_FLOOR2::get
        );

        // Keep old PIDS block entities for migration

        DC_METRO_LED_PIDS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_led_pids"),
                BlockDCMetroLEDPIDSEntity::new,
                ModBlocks.DC_METRO_LED_PIDS::get
        );

        DC_METRO_NEW_LED_PIDS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_new_led_pids"),
                BlockDCMetroNewLEDPIDSEntity::new,
                ModBlocks.DC_METRO_NEW_LED_PIDS::get
        );

        DC_METRO_LCD_PIDS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_lcd_pids"),
                BlockDCMetroLCDPIDSEntity::new,
                ModBlocks.DC_METRO_LCD_PIDS::get
        );

        DC_METROBUS_PIDS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metrobus_pids"),
                BlockDCMetrobusPIDSEntity::new,
                ModBlocks.DC_METROBUS_PIDS::get
        );

        DC_METRO_STATION_NAME_WALL = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_station_name_wall"),
                BlockDCMetroStationNameWallEntity::new,
                ModBlocks.DC_METRO_STATION_NAME_WALL::get
        );

        DC_METRO_STATION_NAME_POLE = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_station_name_pole"),
                BlockDCMetroStationNamePoleEntity::new,
                ModBlocks.DC_METRO_STATION_NAME_POLE::get
        );

        DC_METRO_STATION_NAME_ENTRANCE_CEILING = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_station_name_entrance_ceiling"),
                BlockDCMetroStationNameEntranceCeilingEntity::new,
                ModBlocks.DC_METRO_STATION_NAME_ENTRANCE_CEILING::get
        );

        DC_METRO_STATION_POLE = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_station_pole"),
                BlockDCMetroStationPoleEntity::new,
                ModBlocks.DC_METRO_STATION_POLE_2::get,
                ModBlocks.DC_METRO_STATION_POLE_2_D::get
        );

        DC_METRO_PLATFORM_POLE = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_platform_pole"),
                BlockDCMetroPlatformPoleEntity::new,
                ModBlocks.DC_METRO_PLATFORM_POLE_2::get,
                ModBlocks.DC_METRO_PLATFORM_POLE_2_D::get,
                ModBlocks.DC_METRO_PLATFORM_POLE_3::get,
                ModBlocks.DC_METRO_PLATFORM_POLE_3_D::get
        );

        DC_METRO_PSD_DOOR = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_psd_door"),
                BlockDCMetroPSDDoorEntity::new,
                ModBlocks.DC_METRO_PSD_DOOR::get
        );

        DC_METRO_PSD_GLASS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_psd_glass"),
                BlockDCMetroPSDGlassEntity::new,
                ModBlocks.DC_METRO_PSD_GLASS::get
        );

        DC_METRO_PSD_2_DOOR = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_psd_2_door"),
                BlockDCMetroPSD2DoorEntity::new,
                ModBlocks.DC_METRO_PSD_2_DOOR::get
        );

        DC_METRO_PSD_2_GLASS = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metro_psd_2_glass"),
                BlockDCMetroPSD2GlassEntity::new,
                ModBlocks.DC_METRO_PSD_2_GLASS::get
        );

        DC_METROBUS_SIGN = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metrobus_sign"),
                BlockDCMetrobusSignEntity::new,
                ModBlocks.DC_METROBUS_SIGN::get
        );

        DC_METROBUS_STATION_NAME = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "dc_metrobus_station_name"),
                BlockDCMetrobusStationNameEntity::new,
                ModBlocks.DC_METROBUS_STATION_NAME::get
        );

        NYC_SUBWAY_STATION_NAME_PILLAR = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "nyc_subway_station_name_pillar"),
                BlockNYCSubwayStationNamePillarEntity::new,
                ModBlocks.NYC_SUBWAY_STATION_NAME_PILLAR::get
        );

        NYC_SUBWAY_STATION_NAME_WALL = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "nyc_subway_station_name_wall"),
                BlockNYCSubwayStationNameWallEntity::new,
                ModBlocks.NYC_SUBWAY_STATION_NAME_WALL::get
        );

        NYC_SUBWAY_STATION_NAME_ENTRANCE = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "nyc_subway_station_name_entrance"),
                BlockNYCSubwayStationNameEntranceEntity::new,
                ModBlocks.NYC_SUBWAY_STATION_NAME_ENTRANCE::get
        );

        NYC_SUBWAY_STATION_NAME_TILE_1 = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "nyc_subway_station_name_tile_1"),
                BlockNYCSubwayStationNameTile1Entity::new,
                ModBlocks.NYC_SUBWAY_STATION_NAME_TILE_1::get
        );

        NYC_SUBWAY_STATION_NAME_TILE_2 = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "nyc_subway_station_name_tile_2"),
                BlockNYCSubwayStationNameTile2Entity::new,
                ModBlocks.NYC_SUBWAY_STATION_NAME_TILE_2::get
        );

        NYC_SUBWAY_ENTRANCE_1_SIGN = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "nyc_subway_entrance_1_sign"),
                BlockNYCSubwayEntrance1SignEntity::new,
                ModBlocks.NYC_SUBWAY_ENTRANCE_1_SIGN::get
        );

        NYC_SUBWAY_ENTRANCE_2_SIGN = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "nyc_subway_entrance_2_sign"),
                BlockNYCSubwayEntrance2SignEntity::new,
                ModBlocks.NYC_SUBWAY_ENTRANCE_2_SIGN::get
        );

        NYC_SUBWAY_EMERGENCY_EXIT_DOOR = MTRUSAddon.registry.registerBlockEntityType(
                new Identifier(MTRUSAddon.MOD_ID, "nyc_subway_emergency_exit_door"),
                BlockNYCSubwayEmergencyExitDoorEntity::new,
                ModBlocks.NYC_SUBWAY_EMERGENCY_EXIT_DOOR::get
        );
    }

    private ModBlockEntityTypes() {}
}