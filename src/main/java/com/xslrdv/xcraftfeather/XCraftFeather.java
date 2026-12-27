/*
 * X Craft Feather - Adds a vanilla-friendly, balanced full crafting cycle for Feathers without killing animals.
 * Copyright (C) 2026 xslrdv
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published
 * by the Free Software Foundation, version 3 of the License.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.xslrdv.xcraftfeather;

import com.xslrdv.xcraftfeather.registry.ModCreativeTabs;
import com.xslrdv.xcraftfeather.registry.ModItems;
import com.xslrdv.xcraftfeather.registry.ModRecipes;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(XCraftFeather.MODID)
public class XCraftFeather {
    public static final String MODID = "xcraftfeather";

    public XCraftFeather(IEventBus modEventBus) {
        ModItems.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}
