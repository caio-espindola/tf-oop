# tf-oop
Trabalho Final da disciplina de Programação Orientada a Objetos

LINK PARA VIDEO: [LINK](https://youtu.be/x9QSuaQe6wI)

TO DO:

 - Implementar GUI (Mora)
 - - criar as paginas para cada ambiente
 - - criar as funcionalidades previstas no backend
 - - deixar bonito (joga no claude)
 - - conectar tudo pra entrega final
 - Implementar Mecanicas (Caio)
 - - Criar a logica de combate dos inimigos
 - - Criar o randomizador de encounters
 - - Criar o randomizador de items
 - - Criar os itens unicos
 - - Criar as mecanicas de guilda (Loja, inventario global, etc)
 - - Implementar save + load
 - - Adicionar acompanhamento de stats em tempo real em combate
 - - consertar posicionamento dos avatares em combate
 - - nomes unicos pra inimigos em combate


IDEIAS:

 - copiar buriedbornes na cara dura
 - implementar ações como interfaces funcionais
 - cada heroi tem um array de skills (que implementam a interface Action)
 - novos skills são desbloqueados ao subir de nivel
 - ao chegar no nivel maximo, desbloqueia um skill supremo apelão
 - 3 slots fixos no inventario (arma, armadura, amuleto)
 - 3 raridades de item (common, rare, legendary)
 - comum tem um efeito basico, rare tem um buff forte e um debuff, legendary tem um efeito que altera as mecanicas
 - inventario global para poções?
 - sistema de efeitos temporarios (damage-over-time, buffs, debuffs)
 - cada inimigo tem um efeito permanente
 - 

INIMIGOS:

 - Glitch Goblin:
    HP: bem pouco
    Mana: 0
    Skills: Attack, Evade
    Trait: Cowardly - Chance de escapar da luta com vida baixa, rendendo menos XP

 - Syntax Skeleton:
    HP: pouco
    Mana: bem pouco?
    Skills: Attack, Block
    Trait: Undying - Revive uma vez depois de morrer

 - RAM Rogue:
    HP: medio
    Mana: pouco
    Skills: Attack, Evade, Feint
    Trait: Thief - Chance de remover um dos items de um personagem no inicio da luta

 - Data Dragon:
    HP: alto
    Mana: medio
    Skills: Attack, Wind, Fire Breath
    Trait: Fearsome - Personagens tem uma chance de perder a rodada

 - Null Lich:
    HP: Muito Alto
    Mana: Muito Alto
    Skills: Attack, Raise Dead, Steal Life, Ultimate: 
    Trait: Necromancer - Não pode ser atacado enquanto existirem esqueletos vivos

HEROIS:

 - Warrior:
    HP: alto
    Mana: bem baixo
    Skills: Attack, Block
    Skill desbloqueavel: Parry
    Ultimate: Try-Catch (Boogie-Woogie)

 - Archer:
    HP: medio
    Mana: baixo
    Skills: Arrow, Evade
    Skill desbloqueavel: Focus
    Ultimate: Parallel Reduce (Malevolent Shrine)

 - Mage:
    HP: baixo
    Mana: alto
    Skills: Magic Missile, Mage Shield
    Skill desbloqueavel: Hex
    Ultimate: Null Pointer (Hollow Purple)

 - Cleric:
    HP: medio
    Mana: medio
    Skills: Smite, Heal
    Skill desbloqueavel: Warding Zone
    Ultimate: Claude (mahoraga)

